export type UserRole = "ADMIN" | "DOCTOR" | "RECEPTIONIST";

export interface AuthUser {
  email: string;
  role: UserRole;
}

export interface AuthResponse {
  accessToken: string;
  tokenType: string;
  email: string;
  role: UserRole;
}

export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
}

export interface Doctor {
  id: string;
  doctorCode: string;
  firstName: string;
  lastName: string;
  specialization: string;
  createdAt: string;
  updatedAt: string;
}

export interface Patient {
  id: string;
  patientCode: string;
  firstName: string;
  lastName: string;
  dateOfBirth: string;
  gender: string;
  phoneNumber: string;
  email?: string | null;
  address?: string | null;
  createdAt: string;
  updatedAt: string;
}

export type EncounterStatus = "SCHEDULED" | "IN_PROGRESS" | "COMPLETED" | "CANCELLED";

export interface Encounter {
  id: string;
  encounterCode: string;
  patientId: string;
  patientCode: string;
  patientName: string;
  doctorId: string;
  doctorCode: string;
  doctorName: string;
  visitDate: string;
  reason: string;
  diagnosis?: string | null;
  status: EncounterStatus;
  createdAt: string;
  updatedAt: string;
}

export interface Medication {
  id: string;
  medicationName: string;
  description?: string | null;
  strength: string;
  form: string;
  createdAt: string;
  updatedAt: string;
}

export interface PrescriptionItem {
  id: string;
  medicationId: string;
  medicationName: string;
  strength: string;
  form: string;
  dosage: string;
  frequency: string;
  duration: string;
  instructions?: string | null;
}

export interface Prescription {
  id: string;
  prescriptionCode: string;
  encounterId: string;
  encounterCode: string;
  notes?: string | null;
  items: PrescriptionItem[];
  createdAt: string;
}