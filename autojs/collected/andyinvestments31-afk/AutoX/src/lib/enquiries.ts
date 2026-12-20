import { collection, addDoc, serverTimestamp } from "firebase/firestore";
import { db, handleFirestoreError, OperationType } from "./firebase";
import { Enquiry } from "../types";

export interface SubmitEnquiryParams {
  name: string;
  email: string;
  phone?: string;
  message: string;
  vehicleId?: string;
  vehicleName?: string;
  itemId?: string;
  itemName?: string;
  itemReference?: string;
  country?: string;
  preferredContact?: "Email" | "Phone" | "WhatsApp";
  sourceUrl?: string;
}

export async function submitEnquiry(params: SubmitEnquiryParams): Promise<{ success: boolean; id?: string; error?: string }> {
  // 1. Validation
  const name = params.name.trim();
  const email = params.email.trim();
  const message = params.message.trim();
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

  if (!name) {
    throw new Error("Please enter your name.");
  }
  if (!email || !emailRegex.test(email)) {
    throw new Error("Please enter a valid email address.");
  }
  if (!message) {
    throw new Error("Please enter your inquiry message.");
  }

  const resolvedVehicleId = params.vehicleId || params.itemId || "GENERAL";
  const resolvedVehicleName = params.vehicleName || params.itemName || "General Vehicle Enquiry";
  const resolvedReference = params.itemReference || (resolvedVehicleId !== "GENERAL" ? `AUTO-${resolvedVehicleId.substring(0, 8).toUpperCase()}` : "N/A");

  const payload: Enquiry = {
    name,
    email,
    phone: params.phone?.trim() || "",
    message,
    vehicleId: resolvedVehicleId,
    vehicleName: resolvedVehicleName,
    itemId: resolvedVehicleId,
    itemName: resolvedVehicleName,
    itemReference: resolvedReference,
    vehicleInfo: `${resolvedVehicleName} (Ref: ${resolvedReference})`,
    country: params.country?.trim() || "",
    preferredContact: params.preferredContact || "Email",
    sourceUrl: params.sourceUrl || (typeof window !== "undefined" ? window.location.href : ""),
    status: "New",
    createdAt: new Date().toISOString(),
  };

  // 2. Save to Firestore `enquiries` collection
  let docId = "";
  try {
    const docRef = await addDoc(collection(db, "enquiries"), {
      ...payload,
      timestamp: serverTimestamp(),
    });
    docId = docRef.id;
  } catch (err) {
    console.error("Failed to save enquiry to database:", err);
    try {
      handleFirestoreError(err, OperationType.CREATE, "enquiries");
    } catch (_) {
      // Continue to notification fallback
    }
  }

  // 3. Post to Netlify Form for built-in email notification & Netlify dashboard storage
  try {
    const formData = new URLSearchParams();
    formData.append("form-name", "enquiry");
    formData.append("name", payload.name);
    formData.append("email", payload.email);
    formData.append("phone", payload.phone || "");
    formData.append("message", payload.message);
    formData.append("vehicleId", payload.vehicleId || "");
    formData.append("vehicleName", payload.vehicleName || "");
    formData.append("itemName", payload.itemName || "");
    formData.append("itemId", payload.itemId || "");
    formData.append("itemReference", payload.itemReference || "");
    formData.append("country", payload.country || "");
    formData.append("subject", `New AutoOxx Enquiry — ${payload.vehicleName || payload.itemName || "General"} — ${payload.itemReference || "N/A"}`);
    formData.append("sourceUrl", payload.sourceUrl || "");
    formData.append("date", payload.createdAt);

    await fetch("/", {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded" },
      body: formData.toString(),
    });
  } catch (netErr) {
    console.warn("Netlify form post notification fallback:", netErr);
  }

  // 4. Try Netlify serverless function if deployed
  try {
    await fetch("/.netlify/functions/enquiry", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        ...payload,
        subject: `New AutoOxx Enquiry — ${payload.vehicleName || payload.itemName || "General"} — ${payload.itemReference || "N/A"}`,
      }),
    }).catch(() => {});
  } catch (_) {
    // optional serverless dispatch
  }

  return { success: true, id: docId };
}
