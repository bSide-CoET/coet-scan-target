// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Attachment upload endpoint. Multer's disk storage decides the destination folder
// and the on-disk name, and the handler reports the stored name back.
import express, { Request, Response } from "express";
import multer from "multer";
import { randomUUID } from "node:crypto";
import path from "node:path";

const app = express();

const ALLOWED = new Map([["image/png", ".png"], ["image/jpeg", ".jpg"]]);

const storage = multer.diskStorage({
  destination: (req, file, cb) => cb(null, "./private/uploads"),
  filename: (req, file, cb) => {
    const ext = ALLOWED.get(file.mimetype) ?? "";
    cb(null, randomUUID() + ext);
  },
});
const upload = multer({
  storage,
  fileFilter: (req, file, cb) => cb(null, ALLOWED.has(file.mimetype)),
  limits: { fileSize: 2 * 1024 * 1024 },
});

app.post("/upload", upload.single("file"), (req: Request, res: Response) => {
  res.json({ stored: path.basename(req.file?.filename ?? "") });
});

export default app;
