// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Attachment upload endpoint. Multer's disk storage decides the destination folder
// and the on-disk name, and the handler reports the stored name back.
import express, { Request, Response } from "express";
import multer from "multer";

const app = express();

const storage = multer.diskStorage({
  destination: (req, file, cb) => cb(null, "./public/uploads"),
  filename: (req, file, cb) => {
    cb(null, file.originalname);
  },
});
const upload = multer({ storage });

app.post("/upload", upload.single("file"), (req: Request, res: Response) => {
  res.json({ stored: req.file?.filename });
});

export default app;
