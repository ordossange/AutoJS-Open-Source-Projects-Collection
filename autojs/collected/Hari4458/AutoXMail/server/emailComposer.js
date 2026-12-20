const nodemailer = require('nodemailer');

/**
 * Replaces {{column_name}} placeholders with values from rowData.
 * @param {string} template 
 * @param {Record<string, any>} rowData 
 * @param {boolean} boldVariables - Whether to wrap replaced values in <strong>
 * @returns {string}
 */
function substituteVariables(template, rowData = {}, boldVariables = false) {
  if (!template) return '';

  let result = template;
  
  // Replace {{column_name}} tags
  result = result.replace(/\{\{\s*([^}]+)\s*\}\}/g, (match, colName) => {
    const trimmed = colName.trim();
    
    // Find matching key in rowData case-insensitively
    const actualKey = Object.keys(rowData).find(
      k => k.trim().toLowerCase() === trimmed.toLowerCase()
    );

    let val = actualKey !== undefined ? rowData[actualKey] : match;
    if (val === null || val === undefined) val = '';

    if (boldVariables && val !== match && val !== '') {
      return `<strong>${val}</strong>`;
    }
    return String(val);
  });

  return result;
}

/**
 * Generates an HTML report summary for the bulk mail job.
 */
function generateReportHtml(stats, logEmail, jobStartTime) {
  const durationSec = Math.round((Date.now() - jobStartTime) / 1000);
  const failedRows = stats.logs.filter(l => l.status === 'failed');

  return `
    <!DOCTYPE html>
    <html>
    <head>
      <style>
        body { font-family: 'Segoe UI', Arial, sans-serif; background-color: #f8fafc; color: #1e293b; padding: 20px; }
        .container { max-width: 650px; background: #ffffff; margin: 0 auto; border-radius: 12px; border: 1px solid #e2e8f0; padding: 32px; box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.05); }
        .header { text-align: center; border-bottom: 2px solid #f1f5f9; padding-bottom: 20px; margin-bottom: 24px; }
        .logo { font-size: 24px; font-weight: 800; color: #4f46e5; letter-spacing: -0.5px; }
        .title { font-size: 18px; color: #0f172a; margin-top: 6px; }
        .stats-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; margin-bottom: 24px; }
        .stat-box { background: #f8fafc; padding: 16px; border-radius: 8px; text-align: center; border: 1px solid #e2e8f0; }
        .stat-val { font-size: 24px; font-weight: 700; }
        .stat-lbl { font-size: 12px; text-transform: uppercase; color: #64748b; margin-top: 4px; font-weight: 600; }
        .success { color: #16a34a; }
        .failed { color: #dc2626; }
        .total { color: #4f46e5; }
        .table { width: 100%; border-collapse: collapse; margin-top: 16px; font-size: 14px; }
        .table th, .table td { border: 1px solid #e2e8f0; padding: 10px 12px; text-align: left; }
        .table th { background: #f1f5f9; color: #475569; font-weight: 600; }
        .badge-fail { background: #fef2f2; color: #dc2626; font-size: 11px; padding: 2px 8px; border-radius: 9999px; font-weight: 600; }
        .footer { font-size: 12px; color: #94a3b8; text-align: center; margin-top: 32px; border-top: 1px solid #f1f5f9; padding-top: 16px; }
      </style>
    </head>
    <body>
      <div class="container">
        <div class="header">
          <div class="logo">AutoXMail</div>
          <div class="title">Bulk Email Dispatch Report</div>
        </div>

        <div style="margin-bottom: 20px; font-size: 14px; color: #475569;">
          Summary report for sending session completed in <strong>${durationSec}s</strong>.
        </div>

        <div class="stats-grid">
          <div class="stat-box">
            <div class="stat-val total">${stats.total}</div>
            <div class="stat-lbl">Total Queued</div>
          </div>
          <div class="stat-box">
            <div class="stat-val success">${stats.sent}</div>
            <div class="stat-lbl">Successfully Sent</div>
          </div>
          <div class="stat-box">
            <div class="stat-val failed">${stats.failed}</div>
            <div class="stat-lbl">Failed</div>
          </div>
        </div>

        ${failedRows.length > 0 ? `
          <h3 style="font-size: 15px; margin-top: 24px; color: #0f172a;">Failed Deliveries (${failedRows.length})</h3>
          <table class="table">
            <thead>
              <tr>
                <th>#</th>
                <th>Recipient Email</th>
                <th>Error Details</th>
              </tr>
            </thead>
            <tbody>
              ${failedRows.map((r, idx) => `
                <tr>
                  <td>${idx + 1}</td>
                  <td>${r.email}</td>
                  <td><span class="badge-fail">${r.error || 'Delivery Error'}</span></td>
                </tr>
              `).join('')}
            </tbody>
          </table>
        ` : `
          <div style="background: #f0fdf4; border: 1px solid #bbf7d0; color: #166534; padding: 16px; border-radius: 8px; margin-top: 16px; text-align: center; font-weight: 500;">
            🎉 All ${stats.total} emails were dispatched successfully with zero errors!
          </div>
        `}

        <div class="footer">
          Sent automatically by AutoXMail System • ${new Date().toLocaleString()}
        </div>
      </div>
    </body>
    </html>
  `;
}

/**
 * Sends summary report email.
 */
async function sendSummaryReport(dispatchFnOrTransporter, smtpConfigOrFromEmail, logEmail, stats, jobStartTime) {
  if (!logEmail) return;

  try {
    const reportHtml = generateReportHtml(stats, logEmail, jobStartTime);
    const fromAddr = typeof smtpConfigOrFromEmail === 'object' ? smtpConfigOrFromEmail.email : smtpConfigOrFromEmail;
    const mailOpts = {
      from: `"AutoXMail System" <${fromAddr}>`,
      to: logEmail,
      subject: `[Report] AutoXMail Dispatch Summary - ${stats.sent}/${stats.total} Sent`,
      html: reportHtml,
    };

    if (typeof dispatchFnOrTransporter === 'function') {
      await dispatchFnOrTransporter(smtpConfigOrFromEmail, mailOpts);
    } else if (dispatchFnOrTransporter && typeof dispatchFnOrTransporter.sendMail === 'function') {
      await dispatchFnOrTransporter.sendMail(mailOpts);
    }
    console.log(`Summary report email dispatched to ${logEmail}`);
  } catch (err) {
    console.error('Failed to send summary report email:', err);
  }
}

module.exports = {
  substituteVariables,
  generateReportHtml,
  sendSummaryReport
};
