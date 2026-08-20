# Actor

Patient
Doctor / Physician
Nurse
Specialist / Consultant
Lab Technician
Radiologist
Pharmacist
Receptionist / Front Desk
Hospital Admin / Branch Manager
Network Admin
Billing Executive
Insurance Coordinator
Ward Boy / Support Staff
Ambulance Driver / Emergency Staff

# Object

HospitalNetwork
Branch / Hospital
Department
Ward
Bed
Patient
Doctor
Appointment
MedicalRecord / EHR
Encounter / Visit
Diagnosis
Prescription
Admission
BedAssignment
VitalSigns / NursingChart
DischargeSummary
LabTest
LabOrder
LabReport
Medicine / Drug
PharmacyOrder / DispenseRecord
Inventory / Stock
Bill / Invoice
Payment
InsurancePolicy
InsuranceClaim
Notification
Document

# Detailed

## ACTORS / USERS

**Clinical Side:**
1. **Patient** — treatment nay
2. **Doctor / Physician** — diagnose, prescribe, treat kore
3. **Nurse** — patient care, vitals monitoring, medication administration
4. **Specialist / Consultant** — referral-based specialized treatment

**Diagnostic & Pharmacy:**
5. **Lab Technician** — test process kore, report generate kore
6. **Radiologist** — imaging (X-ray/MRI/CT) report kore
7. **Pharmacist** — medicine dispense kore

**Administrative Side:**
8. **Receptionist / Front Desk** — registration, appointment booking
9. **Hospital Admin / Branch Manager** — branch-level operations manage kore
10. **Network Admin** — multi-branch, system-wide control

**Financial Side:**
11. **Billing Executive** — invoice, payment process kore
12. **Insurance Coordinator** — claim process, TPA coordination

**Support Side:**
13. **Ward Boy / Support Staff** — patient movement, non-clinical support
14. **Ambulance Driver / Emergency Staff**

---

## OBJECTS

**Network Structure (Hierarchy):**
```
HospitalNetwork
   └── Branch (Hospital)
          └── Department (Cardiology, Orthopedics...)
                 └── Ward/Room/Bed (IPD hole)
```

1. **HospitalNetwork**
2. **Branch / Hospital**
3. **Department** — Cardiology, Orthopedics, ENT ইত্যাদি
4. **Ward** — General/ICU/Private ward
5. **Bed** — individual bed unit (IPD)

**Patient & Clinical Core:**
6. **Patient** (User-linked profile)
7. **Doctor** (User-linked, with specialization)
8. **Appointment** — OPD booking
9. **Medical Record / EHR (Electronic Health Record)** — patient history master
10. **Encounter / Visit** — ekটা single doctor-patient interaction instance
11. **Diagnosis**
12. **Prescription**

**IPD (Inpatient) Specific:**
13. **Admission** — hospital e ভর্তি record
14. **BedAssignment**
15. **VitalSigns / NursingChart** — periodic monitoring log
16. **DischargeSummary**

**Lab & Diagnostics:**
17. **LabTest** — test catalog (Blood Test, X-ray ইত্যাদি)
18. **LabOrder** — doctor order kore test
19. **LabReport** — result

**Pharmacy:**
20. **Medicine / Drug** — inventory item
21. **PharmacyOrder / Dispense Record**
22. **Inventory / Stock** — medicine stock per branch

**Billing & Insurance:**
23. **Bill / Invoice**
24. **Payment**
25. **InsurancePolicy** — patient er insurance info
26. **InsuranceClaim**

**Communication:**
27. **Notification**
28. **Document** — reports, consent forms, ID proof

---

## 🗺️ High-Level Structural Relationship

```
HospitalNetwork (1) ──── (N) Branch
                            │
                            ├── (N) Department ──── (N) Doctor
                            │                          │
                            │                          └── (N) Appointment
                            ├── (N) Ward ──── (N) Bed
                            └── (N) Pharmacy Inventory

Patient (1) ──── (N) Appointment / Encounter
   │
   ├── (1) MedicalRecord/EHR ──── (N) Diagnosis, Prescription
   ├── (N) Admission ──── (1) BedAssignment, (N) VitalSigns, (1) DischargeSummary
   ├── (N) LabOrder ──── (1) LabReport
   ├── (N) PharmacyOrder
   ├── (N) Bill ──── (1) Payment, (N) InsuranceClaim
   └── (1) InsurancePolicy
```

---

## ⚠️ Key Structural Differences — Age er domain gulo theke

| Aspect | Hotel (Reservation-based) | Hospital (Clinical-critical) |
|---|---|---|
| Central object | Reservation + GuestFolio | **Encounter/Visit + MedicalRecord** |
| Risk level | Business/financial | **Patient safety — life critical** |
| Data sensitivity | Guest preference | **Protected Health Info (PHI)** — regulatory compliance mandatory |
| New concept | RoomType/Room split | **Encounter-based clinical documentation** — every doctor visit generates structured clinical data |
| New concept 2 | GuestFolio (billing aggregator) | **EHR (longitudinal patient history)** — lifetime record, not per-visit |
| Workflow complexity | Linear (book→stay→checkout) | **Branching, multi-department** (OPD→Lab→Pharmacy→Billing, sob parallel/interdependent) |

**Sobcheye important design decision — Encounter vs MedicalRecord:**

```
MedicalRecord (Patient er lifetime EHR — ekটাi thake)
     │
     ├── Encounter #1 (Jan visit — fever)
     │     ├── Diagnosis, Prescription, LabOrder
     │
     ├── Admission #1 (March — surgery, IPD)
     │     ├── VitalSigns[], DischargeSummary
     │
     └── Encounter #2 (June visit — followup)
           ├── Diagnosis, Prescription
```

**MedicalRecord** ekটা **umbrella object** — patient er shomosto clinical history ekhane track hoy, ar protিটা **Encounter/Admission** ekটা **individual event/episode**। Eta accurately model na korle patient history fragmented hoye jay, ja clinical decision-making e serious problem create korte pare।

---

Ei domain **most complex** (28 objects, clinical safety-critical), tai full fill-up er age 2 ta jinis confirm kore nিi: