import api, { apiData } from "@/lib/api";
import type { Doctor, Patient, Encounter, Medication, Prescription, EncounterStatus } from "@/types";

export const services = {
  doctors: {
    list: () => apiData<Doctor[]>(api.get("/doctors")),
    get: (id: string) => apiData<Doctor>(api.get("/doctors/" + id)),
    create: (data: { firstName: string; lastName: string; specialization: string; email: string; phoneNumber: string }) => apiData<Doctor>(api.post("/doctors", data)),
    update: (id: string, data: Partial<Pick<Doctor, "firstName" | "lastName" | "specialization">>) => apiData<Doctor>(api.patch("/doctors/" + id, data)),
  },
  patients: {
    list: () => apiData<Patient[]>(api.get("/patients")),
    get: (id: string) => apiData<Patient>(api.get("/patients/" + id)),
    create: (data: { firstName: string; lastName: string; dateOfBirth: string; gender: string; phoneNumber: string; email?: string; address?: string }) => apiData<Patient>(api.post("/patients", data)),
    update: (id: string, data: Partial<Pick<Patient, "firstName" | "lastName" | "dateOfBirth" | "gender" | "address">>) => apiData<Patient>(api.patch("/patients/" + id, data)),
  },
  encounters: {
    list: () => apiData<Encounter[]>(api.get("/encounters")),
    byPatient: (id: string) => apiData<Encounter[]>(api.get("/encounters/patient/" + id)),
    byDoctor: (id: string) => apiData<Encounter[]>(api.get("/encounters/doctor/" + id)),
    create: (data: { patientId: string; doctorId: string; visitDate: string; reason: string }) => apiData<Encounter>(api.post("/encounters", data)),
    update: (id: string, data: { visitDate: string; reason: string; diagnosis: string }) => apiData<Encounter>(api.patch("/encounters/" + id, data)),
    updateStatus: (id: string, status: EncounterStatus) => apiData<string>(api.patch("/encounters/" + id + "/status/" + status)),
  },
  medications: {
    list: () => apiData<Medication[]>(api.get("/medications")),
    search: (name: string) => apiData<Medication[]>(api.get("/medications/search", { params: { name } })),
    create: (data: { medicationName: string; description?: string; strength: string; form: string }) => apiData<Medication>(api.post("/medications", data)),
    update: (id: string, data: Partial<Pick<Medication, "medicationName" | "description" | "strength" | "form">>) => apiData<Medication>(api.patch("/medications/" + id, data)),
  },
  prescriptions: {
    list: () => apiData<Prescription[]>(api.get("/prescriptions")),
    byEncounter: (id: string) => apiData<Prescription[]>(api.get("/prescriptions/encounter/" + id)),
    create: (data: { encounterId: string; notes?: string; items: { medicationId: string; dosage: string; frequency: string; duration: string; instructions?: string }[] }) => apiData<Prescription>(api.post("/prescriptions", data)),
  },
};