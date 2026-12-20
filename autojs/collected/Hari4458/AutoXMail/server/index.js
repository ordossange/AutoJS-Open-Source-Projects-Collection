const express = require('express');
const cors = require('cors');
const nodemailer = require('nodemailer');
const multer = require('multer');
const { splitPdfPages, getPdfPageCount } = require('./pdfSplitter');
const { substituteVariables, sendSummaryReport } = require('./emailComposer');

const path = require('path');

const app = express();
const upload = multer({ limits: { fileSize: 50 * 1024 * 1024 } }); // 50MB max upload

app.use(cors());
app.use(express.json({ limit: '10mb' }));
app.use(express.urlencoded({ extended: true, limit: '10mb' }));

// Serve static frontend files built in /dist
app.use(express.static(path.join(__dirname, '../dist')));

// In-memory store for active bulk send sessions
const activeSessions = new Map();

// Helper to get transport settings based on provider
function getTransporterConfig(config) {
  const provider = (config.provider || '').toLowerCase();
  const email = (config.email || '').trim();
  // Strip whitespace spaces often copied into App Passwords (e.g., 'abcd efgh ijkl mnop' -> 'abcdefghijklmnop')
  const appPassword = (config.appPassword || '').replace(/\s+/g, '');
  let host = (config.host || '').trim();
  let port = Number(config.port) || 587;
  const isSecure = typeof config.secure === 'boolean' ? config.secure : (port === 465);

  // Infer host from provider if not explicitly provided
  if (!host) {
    if (provider.includes('gmail')) host = 'smtp.gmail.com';
    else if (provider.includes('outlook')) host = 'smtp.office365.com';
    else if (provider.includes('yahoo')) host = 'smtp.mail.yahoo.com';
    else if (provider.includes('zoho')) host = 'smtp.zoho.com';
  }

  const transportOpts = {
    host: host || 'smtp.zoho.com',
    port: port,
    secure: isSecure,
    auth: {
      user: email,
      pass: appPassword,
    },
    connectionTimeout: 10000, // 10s timeout for cloud environments
    greetingTimeout: 10000,
    socketTimeout: 12000,
    tls: {
      rejectUnauthorized: false,
    }
  };

  // For non-465 ports (like 587), enforce requireTLS for secure STARTTLS handshake
  if (!isSecure) {
    transportOpts.requireTLS = true;
  }

  return nodemailer.createTransport(transportOpts);
}

// Universal Mail Dispatcher (Supports HTTP APIs like Resend over HTTPS Port 443 + Nodemailer SMTP)
async function dispatchMail(smtpConfig, mailOptions) {
  const provider = (smtpConfig.provider || '').toLowerCase();

  if (provider.includes('resend')) {
    const apiKey = (smtpConfig.appPassword || '').trim();
    const fromEmail = (smtpConfig.email || '').trim();

    const payload = {
      from: fromEmail.includes('<') ? fromEmail : `AutoXMail <${fromEmail}>`,
      to: Array.isArray(mailOptions.to) ? mailOptions.to : [mailOptions.to],
      subject: mailOptions.subject,
      html: mailOptions.html,
    };

    if (mailOptions.cc) {
      payload.cc = Array.isArray(mailOptions.cc) ? mailOptions.cc : mailOptions.cc.split(',').map(s => s.trim()).filter(Boolean);
    }
    if (mailOptions.bcc) {
      payload.bcc = Array.isArray(mailOptions.bcc) ? mailOptions.bcc : mailOptions.bcc.split(',').map(s => s.trim()).filter(Boolean);
    }
    if (mailOptions.attachments && mailOptions.attachments.length > 0) {
      payload.attachments = mailOptions.attachments.map(att => {
        let base64Content = '';
        if (Buffer.isBuffer(att.content)) {
          base64Content = att.content.toString('base64');
        } else if (typeof att.content === 'string') {
          base64Content = att.content;
        } else if (att.content && att.content.toString) {
          base64Content = Buffer.from(att.content).toString('base64');
        }
        return {
          filename: att.filename,
          content: base64Content,
        };
      });
    }

    const response = await fetch('https://api.resend.com/emails', {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${apiKey}`,
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(payload),
    });

    const data = await response.json();
    if (!response.ok) {
      throw new Error(data.message || data.name || `Resend API Error HTTP ${response.status}`);
    }
    return data;
  } else {
    // Standard Nodemailer SMTP Transporter
    const transporter = getTransporterConfig(smtpConfig);
    return await transporter.sendMail(mailOptions);
  }
}

// 1. SMTP Verification Endpoint
app.post('/api/verify-smtp', async (req, res) => {
  try {
    const { provider, host, port, secure, email, appPassword } = req.body;
    if (!email || !email.trim() || !appPassword || !appPassword.trim()) {
      return res.json({ success: false, message: 'Email Address and App Password / API Key are required.' });
    }

    const cleanProvider = (provider || '').trim();
    const cleanEmail = email.trim();
    const cleanKey = appPassword.trim();

    // 1. Resend API Verification (Port 443 - HTTPS)
    if (cleanProvider.toLowerCase().includes('resend')) {
      try {
        const verifyRes = await fetch('https://api.resend.com/api-keys', {
          headers: { 'Authorization': `Bearer ${cleanKey}` }
        });
        
        if (verifyRes.status === 401) {
          return res.json({
            success: false,
            message: 'Invalid Resend API Key. Please copy your valid key from resend.com/api-keys.'
          });
        }

        return res.json({
          success: true,
          message: 'Resend API Key verified successfully via HTTPS Port 443!',
          smtpConfig: {
            provider: 'Resend API (Render Free Tier Recommended)',
            host: 'api.resend.com',
            port: 443,
            secure: true,
            email: cleanEmail,
            appPassword: cleanKey
          }
        });
      } catch (resendErr) {
        return res.json({
          success: false,
          message: `Failed to reach Resend API: ${resendErr.message}`
        });
      }
    }

    // 2. Standard SMTP Verification with Multi-Host / Multi-Port Fallbacks
    let targetPort = Number(port) || 587;
    let targetSecure = typeof secure === 'boolean' ? secure : (targetPort === 465);

    // Candidate configurations to test
    const candidates = [
      { host: host, port: targetPort, secure: targetSecure },
    ];

    if (cleanProvider.toLowerCase().includes('zoho')) {
      candidates.push(
        { host: 'smtp.zoho.com', port: 587, secure: false },
        { host: 'smtppro.zoho.com', port: 587, secure: false },
        { host: 'smtp.zoho.in', port: 587, secure: false },
        { host: 'smtp.zoho.eu', port: 587, secure: false },
        { host: 'smtp.zoho.com', port: 465, secure: true }
      );
    } else if (cleanProvider.toLowerCase().includes('gmail')) {
      candidates.push(
        { host: 'smtp.gmail.com', port: 587, secure: false },
        { host: 'smtp.gmail.com', port: 465, secure: true }
      );
    } else {
      candidates.push(
        { host: host, port: 587, secure: false },
        { host: host, port: 465, secure: true }
      );
    }

    let lastError = null;

    for (const cand of candidates) {
      if (!cand.host) continue;
      try {
        console.log(`Testing SMTP connection to ${cand.host}:${cand.port} (secure: ${cand.secure})...`);
        const transporter = getTransporterConfig({
          provider: cleanProvider,
          host: cand.host,
          port: cand.port,
          secure: cand.secure,
          email: cleanEmail,
          appPassword: cleanKey
        });
        await transporter.verify();

        console.log(`Successfully verified SMTP on ${cand.host}:${cand.port}!`);
        return res.json({
          success: true,
          message: `SMTP verified successfully on ${cand.host}:${cand.port}!`,
          smtpConfig: {
            provider: cleanProvider,
            host: cand.host,
            port: cand.port,
            secure: cand.secure,
            email: cleanEmail,
            appPassword: cleanKey
          }
        });
      } catch (err) {
        console.warn(`SMTP test failed on ${cand.host}:${cand.port} -> ${err.message}`);
        lastError = err;

        // If auth failed (535 or EAUTH), stop trying other ports/hosts because credentials are wrong
        if (err.code === 'EAUTH' || (err.message && (err.message.includes('Invalid login') || err.message.includes('535')))) {
          return res.json({
            success: false,
            message: 'Authentication failed. Please check your Email and App Password. (For Gmail/Zoho/Outlook, ensure you are using an App Password generated in security settings).'
          });
        }
      }
    }

    // If all direct SMTP connection attempts timed out (Render Free Tier Firewall Block)
    let userMsg = lastError?.message || 'Failed to connect to SMTP server.';
    if (lastError && (lastError.code === 'ETIMEDOUT' || lastError.code === 'ESOCKET' || (lastError.message && lastError.message.includes('timed out')))) {
      userMsg = `Connection timed out on all SMTP ports (587/465).\n\nRender Free Tier blocks direct outbound mail ports (25, 465, 587).\n\nSolutions:\n1. Select "Resend API (Render Free Tier Recommended)" in Provider dropdown (Works 100% on Render Free Tier via HTTPS Port 443!).\n2. Or submit an SMTP unblock request in Render dashboard / upgrade Render web service.\n3. Or test locally via npm start.`;
    }

    return res.json({
      success: false,
      message: userMsg,
    });

  } catch (error) {
    return res.json({
      success: false,
      message: error.message || 'Unexpected error during SMTP verification.',
    });
  }
});

// 2. Inspect PDF Page Count Endpoint
app.post('/api/inspect-pdf', upload.single('pdf_file'), async (req, res) => {
  try {
    if (!req.file) {
      return res.status(400).json({ success: false, message: 'No PDF file uploaded.' });
    }
    const pageCount = await getPdfPageCount(req.file.buffer);
    return res.json({ success: true, pageCount });
  } catch (error) {
    return res.status(400).json({ success: false, message: error.message });
  }
});

// 3. Initiate Bulk Email Job
app.post('/api/send-bulk', upload.single('pdf_file'), async (req, res) => {
  try {
    const smtpConfig = JSON.parse(req.body.smtpConfig || '{}');
    const recipients = JSON.parse(req.body.recipients || '[]');
    const emailColumn = req.body.emailColumn || 'email';
    const subject = req.body.subject || '';
    const body = req.body.body || '';
    const cc = req.body.cc || '';
    const bcc = req.body.bcc || '';
    const sendDelay = Number(req.body.sendDelay) || 2000;
    const logEmail = req.body.logEmail || '';
    const boldVariables = req.body.boldVariables === 'true' || req.body.boldVariables === true;

    if (!recipients || recipients.length === 0) {
      return res.status(400).json({ success: false, message: 'No recipient list provided.' });
    }
    if (recipients.length > 500) {
      return res.status(400).json({ success: false, message: 'Maximum 500 recipients allowed per batch.' });
    }

    // Process PDF split if present
    let splitPages = null;
    if (req.file) {
      const pdfBuffer = req.file.buffer;
      splitPages = await splitPdfPages(pdfBuffer);

      if (splitPages.length !== recipients.length) {
        return res.status(400).json({
          success: false,
          mismatch: true,
          message: `Mismatch detected! CSV has ${recipients.length} rows but PDF has ${splitPages.length} pages. Please ensure they match exactly.`,
          csvRows: recipients.length,
          pdfPages: splitPages.length,
        });
      }
    }

    // Generate Session ID
    const sessionId = 'session_' + Date.now() + '_' + Math.random().toString(36).substring(2, 7);

    // Init session record
    const session = {
      id: sessionId,
      total: recipients.length,
      sent: 0,
      failed: 0,
      remaining: recipients.length,
      isFinished: false,
      isCancelled: false,
      logs: [],
      clients: [], // SSE response listeners
      jobStartTime: Date.now(),
      smtpConfig,
      logEmail,
    };

    activeSessions.set(sessionId, session);

    // Start background processing
    processBulkSendJob(session, {
      recipients,
      emailColumn,
      subject,
      body,
      cc,
      bcc,
      sendDelay,
      boldVariables,
      splitPages,
    });

    return res.json({
      success: true,
      sessionId,
      message: 'Bulk email job started successfully.',
    });
  } catch (error) {
    console.error('Error starting bulk send job:', error);
    return res.status(500).json({ success: false, message: error.message });
  }
});

// Helper: Process Bulk Email Job in background with exact delays
async function processBulkSendJob(session, options) {
  const { recipients, emailColumn, subject, body, cc, bcc, sendDelay, boldVariables, splitPages } = options;

  for (let i = 0; i < recipients.length; i++) {
    if (session.isCancelled) {
      console.log(`Job ${session.id} was cancelled by user.`);
      break;
    }

    const rowData = recipients[i];
    const toEmail = rowData[emailColumn] || rowData['email'] || rowData['Email'] || Object.values(rowData)[0];

    const itemLog = {
      index: i + 1,
      email: toEmail || 'Unknown Email',
      status: 'sending',
      timestamp: new Date().toLocaleTimeString(),
      error: null,
    };

    // Push initial status update
    broadcastSessionUpdate(session, itemLog);

    if (!toEmail || !toEmail.includes('@')) {
      itemLog.status = 'failed';
      itemLog.error = 'Invalid email address format';
      session.failed++;
      session.remaining--;
      broadcastSessionUpdate(session, itemLog);
      continue;
    }

    try {
      // Substitute subject and body
      const personalizedSubject = substituteVariables(subject, rowData, false);
      const personalizedBody = substituteVariables(body, rowData, boldVariables);

      const mailOptions = {
        from: `"${session.smtpConfig.email.split('@')[0]}" <${session.smtpConfig.email}>`,
        to: toEmail,
        subject: personalizedSubject,
        html: personalizedBody,
      };

      if (cc) mailOptions.cc = cc;
      if (bcc) mailOptions.bcc = bcc;

      // Attach individual page if PDF was uploaded
      if (splitPages && splitPages[i]) {
        mailOptions.attachments = [
          {
            filename: `Attachment_Page_${i + 1}.pdf`,
            content: splitPages[i].pdfBytes,
            contentType: 'application/pdf',
          },
        ];
      }

      // Send Email via Universal Dispatcher
      await dispatchMail(session.smtpConfig, mailOptions);

      itemLog.status = 'success';
      session.sent++;
      session.remaining--;
    } catch (err) {
      console.error(`Failed sending to ${toEmail}:`, err.message);
      itemLog.status = 'failed';
      itemLog.error = err.message || 'Failed to send';
      session.failed++;
      session.remaining--;
    }

    broadcastSessionUpdate(session, itemLog);

    // Apply delay between emails if not the last item and not cancelled
    if (i < recipients.length - 1 && !session.isCancelled && sendDelay > 0) {
      await new Promise(resolve => setTimeout(resolve, sendDelay));
    }
  }

  session.isFinished = true;
  broadcastSessionUpdate(session);

  // Dispatch final summary report email if logEmail configured
  if (session.logEmail) {
    await sendSummaryReport(dispatchMail, session.smtpConfig, session.logEmail, session, session.jobStartTime);
  }
}

// Broadcast SSE updates to clients
function broadcastSessionUpdate(session, newLogItem = null) {
  if (newLogItem) {
    // Replace or push log item
    const existingIdx = session.logs.findIndex(l => l.index === newLogItem.index);
    if (existingIdx >= 0) {
      session.logs[existingIdx] = newLogItem;
    } else {
      session.logs.push(newLogItem);
    }
  }

  const payload = JSON.stringify({
    sessionId: session.id,
    total: session.total,
    sent: session.sent,
    failed: session.failed,
    remaining: session.remaining,
    isFinished: session.isFinished,
    isCancelled: session.isCancelled,
    logs: session.logs,
  });

  session.clients.forEach(res => {
    res.write(`data: ${payload}\n\n`);
  });
}

// 4. Real-time SSE Progress Stream
app.get('/api/send-progress/:sessionId', (req, res) => {
  const { sessionId } = req.params;
  const session = activeSessions.get(sessionId);

  if (!session) {
    return res.status(404).json({ success: false, message: 'Session not found.' });
  }

  res.setHeader('Content-Type', 'text/event-stream');
  res.setHeader('Cache-Control', 'no-cache');
  res.setHeader('Connection', 'keep-alive');

  session.clients.push(res);

  // Send immediate initial state
  res.write(`data: ${JSON.stringify({
    sessionId: session.id,
    total: session.total,
    sent: session.sent,
    failed: session.failed,
    remaining: session.remaining,
    isFinished: session.isFinished,
    isCancelled: session.isCancelled,
    logs: session.logs,
  })}\n\n`);

  req.on('close', () => {
    session.clients = session.clients.filter(c => c !== res);
  });
});

// 5. Cancel Bulk Send Job Endpoint
app.post('/api/cancel-bulk', (req, res) => {
  const { sessionId } = req.body;
  const session = activeSessions.get(sessionId);

  if (!session) {
    return res.status(404).json({ success: false, message: 'Session not found.' });
  }

  session.isCancelled = true;
  broadcastSessionUpdate(session);

  return res.json({ success: true, message: 'Bulk email job cancelled.' });
});

const PORT = process.env.PORT || 5000;
app.listen(PORT, () => {
  console.log(`BulkMailer Pro backend listening on port ${PORT}`);
});
