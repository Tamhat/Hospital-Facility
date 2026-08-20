
═══════════════════════════════════════════
              HOSPITAL NETWORK
═══════════════════════════════════════════

**ATTRIBUTES**
```
networkId
networkName
ownerOrganization
headquarterLocation
totalBranches (derived)
accreditationDetails
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               Branch
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
1 : N               Network Admin
```

**ACTIONS**
```
createNetwork()          → Network Admin
addBranch()                   → Network Admin
setNetworkPolicy()                → Network Admin
```

**BUSINESS RULES**
```
Network-wide policies (drug formulary, protocols) cascade to all Branches unless overridden
```

═══════════════════════════════════════════
              BRANCH / HOSPITAL
═══════════════════════════════════════════

**ATTRIBUTES**
```
branchId
networkId
branchName
address, city
branchType (General/Specialty/Emergency)
totalBeds
licenseNumber
status (Active/UnderMaintenance/Closed)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               HospitalNetwork
1 : N               Department
1 : N               Ward
1 : N               Inventory (pharmacy stock)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
1 : 1               Hospital Admin/Branch Manager
1 : N               Doctor, Nurse, Staff (employed)
```

**ACTIONS**
```
addBranch()             → Network Admin
assignBranchManager()       → Network Admin
updateBranchDetails()           → Hospital Admin
```

**BUSINESS RULES**
```
totalBeds must match sum of Bed records across Wards
License must be valid/non-expired for branch to remain Active
```

═══════════════════════════════════════════
                DEPARTMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
departmentId
branchId
departmentName (Cardiology/Orthopedics/ENT)
headDoctorId
operatingHours
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Branch
1 : N               Doctor
1 : N               Appointment
```

**ACTIONS**
```
createDepartment()      → Hospital Admin
assignHeadDoctor()           → Hospital Admin
```

**BUSINESS RULES**
```
Emergency department must have 24x7 operatingHours (no closure allowed)
```

═══════════════════════════════════════════
                   WARD
═══════════════════════════════════════════

**ATTRIBUTES**
```
wardId
branchId
wardName, wardType (General/ICU/Private/Maternity)
totalBeds
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Branch
1 : N               Bed
```

**ACTIONS**
```
createWard()      → Hospital Admin
```

**BUSINESS RULES**
```
ICU ward requires minimum nurse-to-bed ratio (staffing compliance rule)
```

═══════════════════════════════════════════
                    BED
═══════════════════════════════════════════

**ATTRIBUTES**
```
bedId
wardId
bedNumber
status (Vacant/Occupied/Reserved/UnderCleaning/OutOfService)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Ward
1 : 1               BedAssignment (current)
1 : N               BedAssignment (historical)
```

**ACTIONS**
```
updateBedStatus()      → Nurse, Ward Boy
```

**STATE**
```
Vacant → Reserved → Occupied → UnderCleaning → Vacant
Any → OutOfService (maintenance/infection control)
```

**STATE TRANSITIONS**
```
Vacant → reserveBed(admissionApproved) → Reserved
Reserved → admitPatient → Occupied
Occupied → dischargePatient → UnderCleaning
UnderCleaning → cleaningComplete → Vacant
```

**BUSINESS RULES**
```
Occupied bed cannot be reassigned until discharge + cleaning cycle complete
```

═══════════════════════════════════════════
                  PATIENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
patientId (linked to User)
name, dateOfBirth, gender
bloodGroup
emergencyContact
allergies[]
chronicConditions[]
registeredAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               MedicalRecord/EHR
1 : N               Appointment
1 : N               Admission
1 : 1               InsurancePolicy
1 : N               Bill
```

**ACTIONS**
```
registerPatient()      → Receptionist, Patient (self-service)
updatePatientInfo()         → Receptionist, Doctor
```

**BUSINESS RULES**
```
Duplicate patient prevention via national ID/phone matching
allergies[] must be flagged prominently in every Encounter (patient safety)
```

═══════════════════════════════════════════
                   DOCTOR
═══════════════════════════════════════════

**ATTRIBUTES**
```
doctorId (linked to User)
name
specialization
qualification
licenseNumber
departmentId
consultationFee
availabilitySchedule (JSON)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Department
1 : N               Appointment
1 : N               Encounter
1 : N               Prescription
1 : N               LabOrder
```

**ACTIONS**
```
setAvailability()      → Doctor
updateProfile()             → Doctor, Hospital Admin
```

**BUSINESS RULES**
```
licenseNumber must be verified/valid to practice (compliance)
Doctor cannot be double-booked in overlapping appointment slots
```

═══════════════════════════════════════════
                APPOINTMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
appointmentId
patientId, doctorId, departmentId
appointmentDate, timeSlot
appointmentType (NewConsultation/FollowUp/Emergency)
status (Scheduled/CheckedIn/InProgress/Completed/Cancelled/NoShow)
createdAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Patient
N : 1               Doctor
N : 1               Department
1 : 1               Encounter (on InProgress)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Patient (books)
N : 1               Receptionist (books on behalf)
N : 1               Doctor (attends)
```

**ACTIONS**
```
bookAppointment()      → Patient, Receptionist
rescheduleAppointment()     → Patient, Receptionist
cancelAppointment()             → Patient, Receptionist
checkInPatient()                    → Receptionist
startConsultation()                     → Doctor
completeConsultation()                      → Doctor
markNoShow()                                    → System, Receptionist
```

**STATE**
```
Scheduled → CheckedIn → InProgress → Completed
Scheduled → Cancelled / NoShow
```

**STATE TRANSITIONS**
```
Scheduled → checkInPatient → CheckedIn
CheckedIn → startConsultation(Doctor) → InProgress
InProgress → completeConsultation → Completed (generates Encounter)
Scheduled → cancelAppointment → Cancelled
Scheduled → [timeSlot passed, no checkIn] → NoShow
```

**BUSINESS RULES**
```
Doctor slot double-booking prevented at booking time
Emergency type bypasses normal slot queue (priority insertion)
NoShow tracked per patient (may affect future booking privileges)
```

═══════════════════════════════════════════
           MEDICAL RECORD / EHR
═══════════════════════════════════════════

**ATTRIBUTES**
```
recordId
patientId
bloodGroup, allergies[], chronicConditions[]
familyHistory
immunizationHistory[]
createdAt, lastUpdatedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Patient
1 : N               Encounter
1 : N               Admission
1 : N               Diagnosis (aggregated across encounters)
1 : N               Document (reports, past records)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : N               Doctor (access, per treating relationship)
```

**ACTIONS**
```
createRecord()          → System (on patient registration)
viewRecord()                 → Doctor, Nurse (authorized)
updateRecord()                   → Doctor (via Encounter)
```

**BUSINESS RULES**
```
One MedicalRecord per Patient — lifetime, never deleted (regulatory retention)
Access logged for audit (who viewed/edited, when — compliance requirement)
Only treating Doctor/authorized staff can view full record (privacy)
```

═══════════════════════════════════════════
              ENCOUNTER / VISIT
═══════════════════════════════════════════

**ATTRIBUTES**
```
encounterId
patientId, doctorId, appointmentId
encounterDate
chiefComplaint
clinicalNotes
vitalsSnapshot (BP, temp, pulse at this visit)
encounterType (OPD/Emergency/FollowUp)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               MedicalRecord
N : 1               Appointment
1 : N               Diagnosis
1 : N               Prescription
1 : N               LabOrder
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Doctor (creates)
N : 1               Patient
```

**ACTIONS**
```
createEncounter()      → System (on consultation start)
addClinicalNotes()          → Doctor
closeEncounter()                → Doctor
```

**BUSINESS RULES**
```
Encounter immutable after closure (amendment via addendum, not edit — audit integrity)
Every completed Appointment generates exactly one Encounter
```

═══════════════════════════════════════════
                 DIAGNOSIS
═══════════════════════════════════════════

**ATTRIBUTES**
```
diagnosisId
encounterId
diagnosisCode (ICD-10)
diagnosisName
severity
diagnosedDate
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Encounter
N : 1               MedicalRecord (aggregated view)
```

**ACTIONS**
```
addDiagnosis()      → Doctor
```

**BUSINESS RULES**
```
Standardized coding (ICD-10) mandatory for insurance claim compatibility
```

═══════════════════════════════════════════
               PRESCRIPTION
═══════════════════════════════════════════

**ATTRIBUTES**
```
prescriptionId
encounterId, patientId, doctorId
medicines[] (medicineId, dosage, frequency, duration)
instructions
prescribedDate
status (Active/Dispensed/Expired)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Encounter
1 : 1               PharmacyOrder (on dispensing)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Doctor (writes)
N : 1               Pharmacist (dispenses)
```

**ACTIONS**
```
createPrescription()      → Doctor
dispensePrescription()          → Pharmacist
```

**STATE / TRANSITIONS**
```
Active → dispensePrescription → Dispensed
Active → [validity period passed] → Expired
```

**BUSINESS RULES**
```
Drug interaction check against Patient.allergies before dispensing (safety-critical)
Controlled substances require additional authorization flag
```

═══════════════════════════════════════════
                 ADMISSION
═══════════════════════════════════════════

**ATTRIBUTES**
```
admissionId
patientId, wardId
admittingDoctorId
admissionDate
admissionReason
admissionType (Planned/Emergency)
status (Admitted/UnderTreatment/ReadyForDischarge/Discharged)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Patient
1 : 1               BedAssignment
1 : N               VitalSigns/NursingChart
1 : 1               DischargeSummary
1 : N               LabOrder
1 : N               Prescription
1 : 1               Bill
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Doctor (admitting/attending)
N : N               Nurse (assigned care team)
```

**ACTIONS**
```
admitPatient()          → Doctor, Receptionist
assignBed()                  → Nurse, Admin
updateTreatmentPlan()            → Doctor
markReadyForDischarge()              → Doctor
dischargePatient()                       → Doctor, Nurse
```

**STATE**
```
Admitted → UnderTreatment → ReadyForDischarge → Discharged
```

**STATE TRANSITIONS**
```
[Appointment/Emergency] → admitPatient(assignBed) → Admitted
Admitted → beginTreatment → UnderTreatment
UnderTreatment → doctorApproval → ReadyForDischarge
ReadyForDischarge → dischargePatient(generateSummary) → Discharged
```

**BUSINESS RULES**
```
Discharge requires DischargeSummary + outstanding Bill settlement (or insurance clearance)
Bed auto-released (status=UnderCleaning) on Discharged transition
```

═══════════════════════════════════════════
              BED ASSIGNMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
assignmentId
admissionId, bedId
assignedAt, releasedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Admission
N : 1               Bed
```

**ACTIONS**
```
assignBed()      → Nurse, Admin
transferBed()          → Doctor, Nurse (ward transfer, e.g. General→ICU)
```

**BUSINESS RULES**
```
Bed transfer creates new BedAssignment record, closes previous (historical trail)
```

═══════════════════════════════════════════
         VITAL SIGNS / NURSING CHART
═══════════════════════════════════════════

**ATTRIBUTES**
```
chartId
admissionId
recordedBy (nurseId)
bloodPressure, temperature, pulse, spO2
recordedAt
notes
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Admission
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Nurse (records)
N : 1               Doctor (reviews)
```

**ACTIONS**
```
recordVitals()      → Nurse
flagAbnormal()           → System (auto, threshold-based)
```

**BUSINESS RULES**
```
Abnormal vitals (out of safe range) auto-trigger Notification to attending Doctor/Nurse
Recorded per shift/schedule — append-only log (audit trail)
```

═══════════════════════════════════════════
              DISCHARGE SUMMARY
═══════════════════════════════════════════

**ATTRIBUTES**
```
summaryId
admissionId
diagnosisSummary
treatmentGiven
dischargeCondition
followUpInstructions
medicinesOnDischarge[]
dischargeDate
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Admission
1 : 1               MedicalRecord (archived)
```

**ACTIONS**
```
generateDischargeSummary()      → Doctor
```

**BUSINESS RULES**
```
Mandatory document — Admission cannot close without DischargeSummary
Auto-shared with Patient + linked to MedicalRecord for future reference
```

═══════════════════════════════════════════
                  LAB TEST
═══════════════════════════════════════════

**ATTRIBUTES**
```
testId
testName, testCategory (Blood/Imaging/Pathology)
price
normalRange (reference values)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               LabOrder
```

**ACTIONS**
```
addTestToCatalog()      → Hospital Admin, Lab Head
```

**BUSINESS RULES**
```
normalRange used for auto-flagging abnormal LabReport results
```

═══════════════════════════════════════════
                 LAB ORDER
═══════════════════════════════════════════

**ATTRIBUTES**
```
orderId
encounterId/admissionId, patientId
testId
orderedBy (doctorId)
priority (Routine/Urgent/STAT)
status (Ordered/SampleCollected/InProgress/ReportReady/Cancelled)
orderedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Encounter / Admission
N : 1               LabTest
1 : 1               LabReport
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Doctor (orders)
N : 1               Lab Technician (processes)
```

**ACTIONS**
```
orderTest()          → Doctor
collectSample()           → Lab Technician
processTest()                  → Lab Technician
generateReport()                    → Lab Technician, Radiologist
```

**STATE**
```
Ordered → SampleCollected → InProgress → ReportReady
Ordered → Cancelled
```

**STATE TRANSITIONS**
```
Ordered → collectSample → SampleCollected
SampleCollected → beginProcessing → InProgress
InProgress → generateReport → ReportReady
```

**BUSINESS RULES**
```
STAT priority → auto-escalate, processed ahead of Routine queue
ReportReady auto-notifies ordering Doctor
```

═══════════════════════════════════════════
                LAB REPORT
═══════════════════════════════════════════

**ATTRIBUTES**
```
reportId
labOrderId
resultValues (JSON — parameter: value)
abnormalFlags[]
interpretedBy (radiologist, imaging hole)
reportFileUrl
reportDate
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               LabOrder
1 : N               Document
```

**ACTIONS**
```
finalizeReport()      → Lab Technician, Radiologist
```

**BUSINESS RULES**
```
Result values outside LabTest.normalRange auto-flagged, Critical values trigger immediate Doctor notification
```

═══════════════════════════════════════════
              MEDICINE / DRUG
═══════════════════════════════════════════

**ATTRIBUTES**
```
medicineId
drugName, genericName
manufacturer
category
isControlledSubstance
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               Inventory (stock per branch)
1 : N               Prescription (line item)
```

**BUSINESS RULES**
```
Controlled substance requires additional prescription authorization
```

═══════════════════════════════════════════
                 INVENTORY
═══════════════════════════════════════════

**ATTRIBUTES**
```
inventoryId
branchId, medicineId
stockQuantity
expiryDate
batchNumber
reorderThreshold
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Branch
N : 1               Medicine
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Pharmacist (manages)
```

**ACTIONS**
```
updateStock()          → Pharmacist
raiseReorderAlert()          → System (auto, threshold-based)
```

**BUSINESS RULES**
```
Stock below reorderThreshold auto-triggers Notification to Pharmacist/Admin
Expired batch auto-flagged, blocked from dispensing
```

═══════════════════════════════════════════
             PHARMACY ORDER
═══════════════════════════════════════════

**ATTRIBUTES**
```
orderId
prescriptionId, patientId
dispensedItems[] (medicineId, quantity, batchNumber)
status (Pending/Dispensed/PartiallyDispensed/OutOfStock)
dispensedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Prescription
1 : 1               Bill (charge posts)
N : N               Inventory (stock deduction)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Pharmacist
```

**ACTIONS**
```
dispenseMedicine()      → Pharmacist
```

**STATE / TRANSITIONS**
```
Pending → dispenseMedicine → Dispensed/PartiallyDispensed
Pending → [stock unavailable] → OutOfStock
```

**BUSINESS RULES**
```
Dispensing auto-deducts from Inventory.stockQuantity
Insufficient stock → PartiallyDispensed, remainder flagged for reorder
```

═══════════════════════════════════════════
                BILL / INVOICE
═══════════════════════════════════════════

**ATTRIBUTES**
```
billId
patientId
referenceId (appointmentId/admissionId)
lineItems[] (consultation, lab, pharmacy, room charges)
totalAmount
insuranceCoveredAmount
patientPayableAmount
status (Pending/PartiallyPaid/Paid/InsurancePending)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Patient
1 : 1               Appointment / Admission (polymorphic)
1 : 1               Payment
1 : N               InsuranceClaim
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Billing Executive
```

**ACTIONS**
```
generateBill()          → System (aggregates from all departments)
applyInsurance()             → Insurance Coordinator
finalizeBill()                    → Billing Executive
```

**STATE / TRANSITIONS**
```
Pending → applyInsurance → InsurancePending → claimApproved → PartiallyPaid/Paid
Pending → makePayment(full) → Paid
```

**BUSINESS RULES**
```
Bill aggregates charges from Consultation+Lab+Pharmacy+RoomCharges (multi-source, similar to GuestFolio pattern)
Discharge blocked until Bill.status = Paid or InsuranceClaim approved
```

═══════════════════════════════════════════
                  PAYMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
paymentId
billId
amount
paymentMode
transactionRef
status (Initiated/Success/Failed/Refunded)
paidAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Bill
```

**ACTIONS**
```
makePayment()      → Patient, Billing Executive
refundPayment()         → Billing Executive
```

**BUSINESS RULES**
```
Idempotent transaction handling
```

═══════════════════════════════════════════
              INSURANCE POLICY
═══════════════════════════════════════════

**ATTRIBUTES**
```
policyId
patientId
insuranceProvider
policyNumber
coverageLimit
validFrom, validTo
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Patient
1 : N               InsuranceClaim
```

**ACTIONS**
```
addInsurancePolicy()      → Patient, Insurance Coordinator
verifyPolicy()                 → Insurance Coordinator
```

**BUSINESS RULES**
```
Policy validity checked at claim time (expired policy → claim rejected)
```

═══════════════════════════════════════════
              INSURANCE CLAIM
═══════════════════════════════════════════

**ATTRIBUTES**
```
claimId
policyId, billId
claimAmount
approvedAmount
status (Submitted/UnderReview/Approved/Rejected/Settled)
submittedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               InsurancePolicy
N : 1               Bill
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Insurance Coordinator (submits)
```

**ACTIONS**
```
submitClaim()          → Insurance Coordinator
trackClaimStatus()          → Insurance Coordinator
```

**STATE / TRANSITIONS**
```
Submitted → UnderReview → Approved/Rejected
Approved → Settled
```

**BUSINESS RULES**
```
Rejected claim shifts full amount to patientPayableAmount on Bill
```

═══════════════════════════════════════════
             NOTIFICATION
═══════════════════════════════════════════

**ATTRIBUTES**
```
notificationId, userId
type, title, message
referenceId, isRead, createdAt
```

**BUSINESS RULES**
```
Triggers: appointment-reminder, lab-report-ready, critical-vitals-alert, 
low-stock-alert, bill-generated, claim-status-update
Critical clinical alerts (abnormal vitals/lab) bypass normal queue — immediate push
```

═══════════════════════════════════════════
                 DOCUMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
documentId
referenceId (patientId/labOrderId/admissionId)
referenceType
documentType (LabReport/ConsentForm/IDProof/DischargeSummary)
fileUrl
uploadedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Patient / LabOrder / Admission (polymorphic)
```

**BUSINESS RULES**
```
Consent forms mandatory before surgical/invasive procedures (legal requirement)
Documents retained per regulatory retention period (never hard-deleted)
```