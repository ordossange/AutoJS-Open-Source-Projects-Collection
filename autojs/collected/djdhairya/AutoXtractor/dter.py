from transformers import DetrImageProcessor, DetrForObjectDetection

# Download and save the model locally
model_name = "TahaDouaji/detr-doc-table-detection"

processor = DetrImageProcessor.from_pretrained(model_name)
model = DetrForObjectDetection.from_pretrained(model_name)

# Save to a folder (choose any path you like)
save_path = "./models/detr-doc-table-detection"

processor.save_pretrained(save_path)
model.save_pretrained(save_path)

print(f"Model saved to: {save_path}")