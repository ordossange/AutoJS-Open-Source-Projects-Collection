import React, { useState } from 'react';
import Header from './components/Header';
import SMTPConfig from './components/SMTPConfig';
import DocumentTypeSelector from './components/DocumentTypeSelector';
import CSVUploader from './components/CSVUploader';
import PDFUploader from './components/PDFUploader';
import RichTextEditor from './components/RichTextEditor';
import DelaySelector from './components/DelaySelector';
import SendingProgress from './components/SendingProgress';
import SendReport from './components/SendReport';
import PreviewModal from './components/PreviewModal';
import MismatchModal from './components/MismatchModal';
import { DOCUMENT_CATEGORIES } from './data/documentTemplates';
import { FileText, Send, Eye, AlertCircle, Sparkles, Mail, CheckCircle2 } from 'lucide-react';
import { API_BASE } from './apiConfig';

export default function App() {
  // Navigation & Step State
  const [currentStep, setCurrentStep] = useState('login'); // 'login' | 'compose' | 'sending' | 'report'

  // Page 1: SMTP Config State
  const [smtpConfig, setSmtpConfig] = useState(null);

  // Page 2: Compose State
  const [showDocModal, setShowDocModal] = useState(false);
  const [selectedTemplateId, setSelectedTemplateId] = useState('');
  
  // Recipients & CSV State
  const [sendMode, setSendMode] = useState('bulk'); // 'single' | 'bulk'
  const [singleToEmail, setSingleToEmail] = useState('');
  const [cc, setCc] = useState('');
  const [bcc, setBcc] = useState('');
  
  const [recipientsData, setRecipientsData] = useState(null); // { fileName, rows, columns, totalCount }
  const [emailColumn, setEmailColumn] = useState('email');

  // PDF Attachment State
  const [pdfData, setPdfData] = useState(null); // { file, fileName, pageCount }

  // Email Content State
  const [subject, setSubject] = useState('Important Notification: {{name}}');
  const [body, setBody] = useState('<p>Dear <strong>{{name}}</strong>,</p><p>Please find your documents attached.</p><p>Best regards,<br/>Team</p>');
  const [boldVariables, setBoldVariables] = useState(true);

  // Delay & Log Report Settings
  const [sendDelay, setSendDelay] = useState(2000); // 2 seconds default
  const [logEmail, setLogEmail] = useState('');

  // Modals & Sending Session State
  const [showPreviewModal, setShowPreviewModal] = useState(false);
  const [showMismatchModal, setShowMismatchModal] = useState(false);
  const [activeSessionId, setActiveSessionId] = useState(null);
  const [finalJobStats, setFinalJobStats] = useState(null);

  const [validationError, setValidationError] = useState('');
  const [isSubmitting, setIsSubmitting] = useState(false);

  // Handle SMTP Connection Success
  const handleSMTPSuccess = (config) => {
    setSmtpConfig(config);
    setLogEmail(config.email);
    setCurrentStep('compose');
  };

  // Handle Template Selection from Modal
  const handleSelectTemplate = (item) => {
    setSelectedTemplateId(item.id);
    if (item.subject) setSubject(item.subject);
    if (item.body) setBody(item.body);
  };

  // Handle CSV Data Uploaded
  const handleCSVDataParsed = (parsedObj) => {
    setRecipientsData(parsedObj);
    setEmailColumn(parsedObj.detectedEmailCol);
  };

  // Pre-flight validation before send
  const validateAndProceed = () => {
    setValidationError('');

    if (!smtpConfig?.verified) {
      setValidationError('Please verify your SMTP credentials first.');
      setCurrentStep('login');
      return false;
    }

    if (sendMode === 'single') {
      if (!singleToEmail || !singleToEmail.includes('@')) {
        setValidationError('Please enter a valid recipient email address.');
        return false;
      }
    } else {
      if (!recipientsData || recipientsData.rows.length === 0) {
        setValidationError('Please upload a CSV or Excel recipient list.');
        return false;
      }
      if (recipientsData.rows.length > 500) {
        setValidationError(`Maximum 500 recipients allowed. Your CSV has ${recipientsData.rows.length} rows.`);
        return false;
      }
    }

    if (!subject.trim()) {
      setValidationError('Please enter an email subject.');
      return false;
    }

    if (!body.trim()) {
      setValidationError('Please compose your email body content.');
      return false;
    }

    // PDF page vs CSV rows match check
    if (pdfData && sendMode === 'bulk') {
      if (pdfData.pageCount !== recipientsData.rows.length) {
        setShowMismatchModal(true);
        return false;
      }
    }

    return true;
  };

  // Execute Bulk Mail Dispatch API Call
  const handleExecuteSend = async () => {
    if (!validateAndProceed()) return;

    setIsSubmitting(true);
    setValidationError('');

    try {
      // Build recipient dataset
      let recipientRows = [];
      if (sendMode === 'single') {
        recipientRows = [{ [emailColumn]: singleToEmail, name: singleToEmail.split('@')[0] }];
      } else {
        recipientRows = recipientsData.rows;
      }

      const formData = new FormData();
      formData.append('smtpConfig', JSON.stringify(smtpConfig));
      formData.append('recipients', JSON.stringify(recipientRows));
      formData.append('emailColumn', emailColumn);
      formData.append('subject', subject);
      formData.append('body', body);
      formData.append('cc', cc);
      formData.append('bcc', bcc);
      formData.append('sendDelay', sendDelay);
      formData.append('logEmail', logEmail);
      formData.append('boldVariables', boldVariables);

      if (pdfData?.file) {
        formData.append('pdf_file', pdfData.file);
      }

      const response = await fetch(`${API_BASE}/api/send-bulk`, {
        method: 'POST',
        body: formData,
      });

      const contentType = response.headers.get('content-type');
      if (!contentType || !contentType.includes('application/json')) {
        throw new Error('Backend server unreachable or VITE_API_URL environment variable is missing in deployment.');
      }

      const data = await response.json();

      if (!data.success) {
        if (data.mismatch) {
          setShowMismatchModal(true);
          return;
        }
        throw new Error(data.message || 'Failed to start bulk send job.');
      }

      setActiveSessionId(data.sessionId);
      setCurrentStep('sending');
    } catch (err) {
      setValidationError(err.message || 'Error initializing bulk send.');
    } finally {
      setIsSubmitting(false);
    }
  };

  // Reset and go back to Compose for another batch
  const handleResetAndGoToCompose = () => {
    setRecipientsData(null);
    setPdfData(null);
    setActiveSessionId(null);
    setFinalJobStats(null);
    setCurrentStep('compose');
  };

  const firstRow = sendMode === 'single' ? { [emailColumn]: singleToEmail } : recipientsData?.rows[0];

  return (
    <div className="min-h-screen bg-slate-50 text-slate-800 flex flex-col">
      
      {/* Top Bar Header */}
      <Header
        currentStep={currentStep}
        smtpConfig={smtpConfig}
        onNavigate={setCurrentStep}
        onDisconnect={() => {
          setSmtpConfig(null);
          setCurrentStep('login');
        }}
      />

      {/* Main Container */}
      <main className="flex-1">
        
        {/* Step 1: Login / SMTP Configuration */}
        {currentStep === 'login' && (
          <SMTPConfig
            initialConfig={smtpConfig}
            onConnectSuccess={handleSMTPSuccess}
          />
        )}

        {/* Step 2: Compose & Send Page */}
        {currentStep === 'compose' && (
          <div className="max-w-5xl mx-auto py-8 px-4 space-y-6">
            
            {/* Page Header Title */}
            <div className="flex flex-wrap items-center justify-between gap-4 pb-4 border-b border-slate-200">
              <div>
                <h1 className="text-xl font-bold text-slate-900">Compose & Send Bulk Campaign</h1>
                <p className="text-xs text-slate-500 mt-0.5">Prepare content, personalize variables, and set delivery gap</p>
              </div>

              {/* Template Picker Trigger Button */}
              <button
                type="button"
                onClick={() => setShowDocModal(true)}
                className="bg-indigo-50 hover:bg-indigo-100 text-indigo-700 text-xs font-bold px-4 py-2.5 rounded-xl border border-indigo-200 flex items-center space-x-2 transition-all shadow-2xs"
              >
                <Sparkles className="w-4 h-4 text-indigo-600" />
                <span>Choose Document / Email Type</span>
              </button>
            </div>

            {/* Global Validation Error Notification */}
            {validationError && (
              <div className="p-4 bg-red-50 border border-red-200 rounded-2xl flex items-center space-x-3 text-red-700 text-xs font-semibold">
                <AlertCircle className="w-5 h-5 text-red-500 shrink-0" />
                <span>{validationError}</span>
              </div>
            )}

            {/* Section 1: Recipients & Mode */}
            <div className="bg-white border border-slate-200 rounded-2xl p-6 shadow-xs space-y-4">
              <div className="flex items-center justify-between pb-3 border-b border-slate-100">
                <h3 className="text-xs font-bold uppercase tracking-wider text-slate-700">
                  Recipients & Mail List
                </h3>

                {/* Single vs Bulk Toggle */}
                <div className="bg-slate-100 p-1 rounded-xl flex items-center text-xs font-semibold">
                  <button
                    onClick={() => setSendMode('bulk')}
                    className={`px-3 py-1 rounded-lg transition-all ${
                      sendMode === 'bulk' ? 'bg-white text-indigo-600 shadow-2xs font-bold' : 'text-slate-600'
                    }`}
                  >
                    Bulk CSV / Excel List
                  </button>
                  <button
                    onClick={() => setSendMode('single')}
                    className={`px-3 py-1 rounded-lg transition-all ${
                      sendMode === 'single' ? 'bg-white text-indigo-600 shadow-2xs font-bold' : 'text-slate-600'
                    }`}
                  >
                    Single Recipient
                  </button>
                </div>
              </div>

              {/* From Email Field */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-600 mb-1">
                    From Email Address
                  </label>
                  <input
                    type="text"
                    disabled
                    value={smtpConfig?.email || 'Auto-filled from login'}
                    className="w-full bg-slate-100 border border-slate-200 rounded-xl px-4 py-2.5 text-slate-700 text-xs font-semibold outline-none cursor-not-allowed"
                  />
                </div>

                {sendMode === 'single' && (
                  <div>
                    <label className="block text-xs font-bold uppercase tracking-wider text-slate-600 mb-1">
                      To Address <span className="text-red-500">*</span>
                    </label>
                    <input
                      type="email"
                      placeholder="recipient@domain.com"
                      value={singleToEmail}
                      onChange={(e) => setSingleToEmail(e.target.value)}
                      className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-2.5 text-slate-900 text-xs font-semibold focus:ring-2 focus:ring-indigo-500 outline-none"
                    />
                  </div>
                )}
              </div>

              {/* Bulk CSV Upload Section */}
              {sendMode === 'bulk' && (
                <CSVUploader
                  recipientsData={recipientsData}
                  onDataParsed={handleCSVDataParsed}
                  emailColumn={emailColumn}
                  onEmailColumnChange={setEmailColumn}
                  onClear={() => setRecipientsData(null)}
                />
              )}

              {/* CC & BCC Fields */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4 pt-2">
                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-600 mb-1">
                    CC (Optional)
                  </label>
                  <input
                    type="text"
                    placeholder="cc1@domain.com, cc2@domain.com"
                    value={cc}
                    onChange={(e) => setCc(e.target.value)}
                    className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-2 text-slate-900 text-xs font-medium focus:ring-2 focus:ring-indigo-500 outline-none"
                  />
                </div>
                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-600 mb-1">
                    BCC (Optional)
                  </label>
                  <input
                    type="text"
                    placeholder="bcc1@domain.com, bcc2@domain.com"
                    value={bcc}
                    onChange={(e) => setBcc(e.target.value)}
                    className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-2 text-slate-900 text-xs font-medium focus:ring-2 focus:ring-indigo-500 outline-none"
                  />
                </div>
              </div>
            </div>

            {/* Section 2: Multi-page PDF / Certificate Attachment */}
            <PDFUploader
              pdfFile={pdfData?.file}
              pdfPageCount={pdfData?.pageCount || 0}
              csvRowsCount={recipientsData?.rows?.length || 0}
              onPdfUploaded={setPdfData}
              onRemovePdf={() => setPdfData(null)}
            />

            {/* Section 3: Subject & Email Editor */}
            <div className="bg-white border border-slate-200 rounded-2xl p-6 shadow-xs space-y-4">
              <div>
                <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1">
                  Email Subject <span className="text-red-500">*</span>
                </label>
                <input
                  type="text"
                  placeholder="Enter email subject line..."
                  value={subject}
                  onChange={(e) => setSubject(e.target.value)}
                  className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-2.5 text-slate-900 text-sm font-semibold focus:ring-2 focus:ring-indigo-500 outline-none"
                />
              </div>

              <div>
                <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1">
                  Email Content Editor
                </label>
                <RichTextEditor
                  value={body}
                  onChange={setBody}
                  availableColumns={recipientsData?.columns || ['name', 'department', 'designation']}
                  firstRowData={firstRow}
                  boldVariables={boldVariables}
                  onBoldVariablesChange={setBoldVariables}
                />
              </div>
            </div>

            {/* Section 4: Delay Gap & Log Report Email */}
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              <DelaySelector
                sendDelay={sendDelay}
                onDelayChange={setSendDelay}
              />

              <div className="bg-white border border-slate-200 rounded-2xl p-5 shadow-xs">
                <div className="flex items-center space-x-3 mb-4">
                  <div className="w-10 h-10 rounded-xl bg-indigo-50 border border-indigo-200 flex items-center justify-center text-indigo-600">
                    <Mail className="w-5 h-5" />
                  </div>
                  <div>
                    <h3 className="text-xs font-bold uppercase tracking-wider text-slate-800">
                      Send Summary Log To Email <span className="text-red-500">*</span>
                    </h3>
                    <p className="text-xs text-slate-500 mt-0.5">
                      Receive an automated report email when bulk batch finishes
                    </p>
                  </div>
                </div>

                <input
                  type="email"
                  placeholder="admin@yourdomain.com"
                  value={logEmail}
                  onChange={(e) => setLogEmail(e.target.value)}
                  className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-2.5 text-slate-900 text-xs font-semibold focus:ring-2 focus:ring-indigo-500 outline-none"
                />
              </div>
            </div>

            {/* Section 5: Action Buttons */}
            <div className="pt-4 flex flex-wrap items-center justify-end gap-3 border-t border-slate-200">
              <button
                type="button"
                onClick={() => {
                  if (validateAndProceed()) {
                    setShowPreviewModal(true);
                  }
                }}
                className="px-6 py-3 bg-white hover:bg-slate-50 text-slate-700 text-xs font-bold rounded-xl border border-slate-300 flex items-center space-x-2 transition-all shadow-2xs"
              >
                <Eye className="w-4 h-4 text-slate-500" />
                <span>Preview Email</span>
              </button>

              <button
                type="button"
                disabled={isSubmitting}
                onClick={handleExecuteSend}
                className="px-8 py-3 bg-indigo-600 hover:bg-indigo-700 active:bg-indigo-800 text-white font-extrabold text-xs rounded-xl shadow-md shadow-indigo-100 flex items-center space-x-2 transition-all disabled:opacity-60"
              >
                <Send className="w-4 h-4" />
                <span>Send Emails</span>
              </button>
            </div>

          </div>
        )}

        {/* Step 3: Sending Progress Page */}
        {currentStep === 'sending' && activeSessionId && (
          <SendingProgress
            sessionId={activeSessionId}
            onFinished={(stats) => {
              setFinalJobStats(stats);
              setCurrentStep('report');
            }}
          />
        )}

        {/* Step 4: Final Summary Report Page */}
        {currentStep === 'report' && (
          <SendReport
            stats={finalJobStats}
            logEmail={logEmail}
            onSendAnotherBatch={handleResetAndGoToCompose}
          />
        )}

      </main>

      {/* Categorized Document Type Modal */}
      {showDocModal && (
        <DocumentTypeSelector
          selectedTemplateId={selectedTemplateId}
          onSelectTemplate={handleSelectTemplate}
          onClose={() => setShowDocModal(false)}
        />
      )}

      {/* Email Preview Modal */}
      {showPreviewModal && (
        <PreviewModal
          fromEmail={smtpConfig?.email}
          toEmail={sendMode === 'single' ? singleToEmail : firstRow?.[emailColumn]}
          cc={cc}
          bcc={bcc}
          subject={subject}
          body={body}
          firstRowData={firstRow}
          boldVariables={boldVariables}
          pdfFile={pdfData?.file}
          onClose={() => setShowPreviewModal(false)}
          onConfirmSend={handleExecuteSend}
        />
      )}

      {/* Data Mismatch Warning Modal */}
      {showMismatchModal && (
        <MismatchModal
          csvRows={recipientsData?.rows?.length || 0}
          pdfPages={pdfData?.pageCount || 0}
          onClose={() => setShowMismatchModal(false)}
        />
      )}

    </div>
  );
}
