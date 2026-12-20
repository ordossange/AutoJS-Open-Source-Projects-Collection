export const DOCUMENT_CATEGORIES = [
  {
    category: "HR Letters",
    items: [
      {
        id: "offer_letter",
        title: "Offer Letter",
        subject: "Job Offer Letter - {{designation}} at {{company_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We are pleased to offer you the position of <strong>{{designation}}</strong> at <strong>{{company_name}}</strong>. Your starting date will be <strong>{{start_date}}</strong> with an annual compensation of <strong>{{ctc}}</strong>.</p>
<p>Please review and sign the attached offer details by <strong>{{acceptance_deadline}}</strong>.</p>
<p>Sincerely,<br/>HR Team, {{company_name}}</p>`
      },
      {
        id: "appointment_letter",
        title: "Appointment Letter",
        subject: "Letter of Appointment - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Following your acceptance of our job offer, we are delighted to confirm your official appointment as <strong>{{designation}}</strong> effective from <strong>{{joining_date}}</strong>.</p>
<p>We welcome you to the team and look forward to a rewarding career together.</p>
<p>Warm regards,<br/>Human Resources</p>`
      },
      {
        id: "joining_letter",
        title: "Joining Letter",
        subject: "Joining Confirmation - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>This email confirms your formal joining on <strong>{{joining_date}}</strong> for the role of <strong>{{designation}}</strong> in the <strong>{{department}}</strong> department.</p>
<p>Best regards,<br/>HR Team</p>`
      },
      {
        id: "experience_letter",
        title: "Experience Letter",
        subject: "Experience Certificate - {{name}}",
        body: `<p>To Whom It May Concern,</p>
<p>This is to certify that <strong>{{name}}</strong> was employed with <strong>{{company_name}}</strong> as <strong>{{designation}}</strong> from <strong>{{start_date}}</strong> to <strong>{{end_date}}</strong>.</p>
<p>During their tenure, they demonstrated exemplary performance and professionalism.</p>
<p>Sincerely,<br/>Management Team</p>`
      },
      {
        id: "relieving_letter",
        title: "Relieving Letter",
        subject: "Relieving Confirmation - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We hereby accept your resignation from the position of <strong>{{designation}}</strong>. You are relieved of your duties effective from <strong>{{relieving_date}}</strong>.</p>
<p>We wish you all the success in your future endeavors.</p>
<p>Best regards,<br/>HR Operations</p>`
      },
      {
        id: "internship_letter",
        title: "Internship Letter",
        subject: "Internship Offer - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We are excited to invite you for an internship as <strong>{{intern_role}}</strong> for a duration of <strong>{{duration}}</strong> starting <strong>{{start_date}}</strong>.</p>
<p>Regards,<br/>Talent Acquisition</p>`
      },
      {
        id: "confirmation_letter",
        title: "Confirmation Letter",
        subject: "Employment Confirmation - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Consequent to the successful completion of your probation period, we are pleased to confirm your permanent appointment as <strong>{{designation}}</strong> with effect from <strong>{{confirmation_date}}</strong>.</p>
<p>Congratulations!</p>`
      },
      {
        id: "promotion_letter",
        title: "Promotion Letter",
        subject: "Congratulations on your Promotion, {{name}}!",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We are delighted to promote you to the position of <strong>{{new_designation}}</strong> effective <strong>{{effective_date}}</strong>. Thank you for your hard work and dedication.</p>
<p>Best regards,<br/>Executive Leadership</p>`
      },
      {
        id: "transfer_letter",
        title: "Transfer Letter",
        subject: "Department / Location Transfer - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>This is to inform you that you are being transferred to the <strong>{{new_location}}</strong> branch as <strong>{{designation}}</strong> starting <strong>{{effective_date}}</strong>.</p>`
      },
      {
        id: "salary_revision_letter",
        title: "Salary Revision Letter",
        subject: "Salary Increment & Compensation Revision - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>In recognition of your performance, your annual compensation has been revised to <strong>{{new_salary}}</strong> effective <strong>{{effective_date}}</strong>.</p>`
      },
      {
        id: "warning_letter",
        title: "Warning Letter",
        subject: "Formal Warning Notice - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>This is a formal written warning regarding <strong>{{issue_description}}</strong> observed on <strong>{{date}}</strong>. Please ensure corrective action is taken immediately.</p>`
      },
      {
        id: "termination_letter",
        title: "Termination Letter",
        subject: "Employment Termination Notice - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We regret to inform you that your employment with <strong>{{company_name}}</strong> will be terminated effective <strong>{{effective_date}}</strong> as per company policies.</p>`
      },
      {
        id: "resignation_acceptance_letter",
        title: "Resignation Acceptance Letters",
        subject: "Acceptance of Resignation - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We acknowledge receipt of your resignation email. Your last working day will be <strong>{{last_working_day}}</strong>.</p>`
      },
      {
        id: "employment_contracts",
        title: "Employment Contracts",
        subject: "Employment Contract Agreement - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please find attached your updated Employment Contract. Kindly sign and return a copy by <strong>{{deadline}}</strong>.</p>`
      },
      {
        id: "nda",
        title: "NDA (Non-Disclosure Agreement)",
        subject: "Non-Disclosure & Confidentiality Agreement - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please review and complete the Non-Disclosure Agreement attached with this email.</p>`
      },
      {
        id: "employee_id_letter",
        title: "Employee ID Letters",
        subject: "Employee ID & Credential Details - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your official Employee ID is <strong>{{emp_id}}</strong>. Please keep this for your records.</p>`
      }
    ]
  },
  {
    category: "Certificates",
    items: [
      {
        id: "course_cert",
        title: "Course Completion Certificates",
        subject: "Certificate of Course Completion - {{course_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Congratulations on completing the <strong>{{course_name}}</strong> course! Your official certificate of completion is attached to this email.</p>
<p>Best regards,<br/>Education Team</p>`
      },
      {
        id: "training_cert",
        title: "Training Certificates",
        subject: "Certificate of Training - {{training_topic}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>This certificate confirms your successful participation in the <strong>{{training_topic}}</strong> training program held on <strong>{{date}}</strong>.</p>`
      },
      {
        id: "participation_cert",
        title: "Participation Certificates",
        subject: "Certificate of Participation - {{event_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Thank you for participating in <strong>{{event_name}}</strong>. Please find your certificate attached.</p>`
      },
      {
        id: "achievement_cert",
        title: "Achievement Certificates",
        subject: "Certificate of Achievement - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We are proud to award you the Certificate of Achievement for outstanding performance in <strong>{{field}}</strong>.</p>`
      },
      {
        id: "appreciation_cert",
        title: "Appreciation Certificates",
        subject: "Certificate of Appreciation - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>In recognition of your valuable contributions to <strong>{{project_name}}</strong>, please accept this Certificate of Appreciation.</p>`
      },
      {
        id: "internship_cert",
        title: "Internship Certificates",
        subject: "Internship Completion Certificate - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Thank you for completing your internship with us. Your official certificate is attached.</p>`
      },
      {
        id: "workshop_cert",
        title: "Workshop Certificates",
        subject: "Workshop Certificate - {{workshop_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Here is your official certificate for attending the <strong>{{workshop_name}}</strong> workshop.</p>`
      },
      {
        id: "webinar_cert",
        title: "Webinar Certificates",
        subject: "Webinar Certificate - {{webinar_title}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Thank you for joining our webinar on <strong>{{webinar_title}}</strong>. Attached is your certificate of attendance.</p>`
      },
      {
        id: "award_cert",
        title: "Award Certificates",
        subject: "Excellence Award Certificate - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Congratulations on winning the <strong>{{award_name}}</strong> award! Please find your digital certificate attached.</p>`
      },
      {
        id: "recognition_cert",
        title: "Recognition Certificates",
        subject: "Special Recognition Certificate - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We recognize and appreciate your exceptional efforts. Please find your certificate attached.</p>`
      }
    ]
  },
  {
    category: "Internal Communications",
    items: [
      {
        id: "welcome_email",
        title: "Welcome Emails",
        subject: "Welcome to {{company_name}}, {{name}}!",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Welcome aboard! We are super excited to have you join our team as <strong>{{designation}}</strong>.</p>
<p>Cheers,<br/>Team {{company_name}}</p>`
      },
      {
        id: "onboarding_email",
        title: "Onboarding Emails",
        subject: "Day 1 Onboarding Instructions - {{name}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Here are your Day 1 schedule details and login credentials to get started.</p>`
      },
      {
        id: "company_announcement",
        title: "Company Announcements",
        subject: "Important Company Announcement: {{title}}",
        body: `<p>Dear Team,</p>
<p>{{announcement_body}}</p>
<p>Best regards,<br/>Executive Management</p>`
      },
      {
        id: "holiday_notification",
        title: "Holiday Notifications",
        subject: "Holiday Announcement - {{holiday_name}}",
        body: `<p>Dear All,</p>
<p>Please note that our offices will remain closed on <strong>{{holiday_date}}</strong> on account of <strong>{{holiday_name}}</strong>.</p>`
      },
      {
        id: "payroll_notification",
        title: "Payroll Notifications",
        subject: "Salary Processed for {{month}} - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your salary for the month of <strong>{{month}}</strong> has been processed and credited to your account.</p>`
      },
      {
        id: "policy_update",
        title: "Policy Updates",
        subject: "Policy Update Notification: {{policy_name}}",
        body: `<p>Dear Employees,</p>
<p>We have updated our <strong>{{policy_name}}</strong>. Please review the new guidelines attached.</p>`
      },
      {
        id: "perf_review",
        title: "Performance Review Invitations",
        subject: "Performance Review Schedule - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your annual performance review is scheduled for <strong>{{review_date}}</strong> at <strong>{{time}}</strong>.</p>`
      },
      {
        id: "benefits_enrollment",
        title: "Benefits Enrollment Emails",
        subject: "Annual Health Benefits Enrollment Window Open",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>The annual health insurance and benefits enrollment window is open until <strong>{{deadline}}</strong>.</p>`
      },
      {
        id: "compliance_reminder",
        title: "Compliance Reminders",
        subject: "Mandatory Compliance Training Reminder",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please complete your pending compliance training by <strong>{{due_date}}</strong>.</p>`
      },
      {
        id: "employee_surveys",
        title: "Employee Surveys",
        subject: "We Value Your Feedback! Employee Engagement Survey",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Please take 5 minutes to fill out our confidential employee survey.</p>`
      },
      {
        id: "event_invitations",
        title: "Event Invitations",
        subject: "Invitation: {{event_title}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>You are invited to join us for <strong>{{event_title}}</strong> on <strong>{{event_date}}</strong>.</p>`
      }
    ]
  },
  {
    category: "Education",
    items: [
      {
        id: "admission_letter",
        title: "Admission Letters",
        subject: "Offer of Admission - {{institution_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Congratulations! You have been accepted into the <strong>{{program_name}}</strong> for the academic year <strong>{{academic_year}}</strong>.</p>`
      },
      {
        id: "enrollment_confirm",
        title: "Enrollment Confirmations",
        subject: "Enrollment Confirmed - Roll No: {{roll_number}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your enrollment in <strong>{{course_name}}</strong> is confirmed. Your official Roll Number is <strong>{{roll_number}}</strong>.</p>`
      },
      {
        id: "fee_receipt",
        title: "Fee Receipts",
        subject: "Fee Payment Receipt #{{receipt_no}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Thank you for your payment of <strong>{{amount}}</strong> towards tuition fees.</p>`
      },
      {
        id: "hall_ticket",
        title: "Exam Hall Tickets",
        subject: "Examination Hall Ticket - {{exam_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your Hall Ticket for <strong>{{exam_name}}</strong> is ready. Please find the details attached.</p>`
      },
      {
        id: "result_notification",
        title: "Result Notifications",
        subject: "Semester Examination Results - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your results for <strong>{{term_name}}</strong> have been declared. Grade / Marks: <strong>{{grade}}</strong>.</p>`
      },
      {
        id: "course_schedule",
        title: "Course Schedules",
        subject: "Class Schedule & Timetable - {{semester}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please find attached your timetable for the upcoming semester.</p>`
      },
      {
        id: "assignment_reminder",
        title: "Assignment Reminders",
        subject: "Reminder: {{assignment_name}} Due Soon",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>This is a reminder that your assignment <strong>{{assignment_name}}</strong> is due on <strong>{{due_date}}</strong>.</p>`
      },
      {
        id: "learning_materials",
        title: "Learning Materials",
        subject: "Study Materials & Lecture Notes - {{topic}}",
        body: `<p>Hi Students,</p>
<p>Here are the lecture notes and reference materials for <strong>{{topic}}</strong>.</p>`
      },
      {
        id: "graduation_cert",
        title: "Graduation Certificates",
        subject: "Graduation Certificate - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Congratulations on your graduation! Attached is your official graduation degree certificate.</p>`
      }
    ]
  },
  {
    category: "Business Documents",
    items: [
      {
        id: "invoice",
        title: "Invoices",
        subject: "Invoice #{{invoice_number}} from {{company_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please find attached Invoice <strong>#{{invoice_number}}</strong> for total amount <strong>{{total_amount}}</strong> due on <strong>{{due_date}}</strong>.</p>`
      },
      {
        id: "payment_receipt",
        title: "Payment Receipts",
        subject: "Payment Received Receipt #{{receipt_no}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We confirm receipt of payment <strong>{{amount}}</strong> for invoice #{{invoice_number}}.</p>`
      },
      {
        id: "quotation",
        title: "Quotations",
        subject: "Price Quotation for {{project_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Thank you for reaching out. Attached is our formal price quotation for <strong>{{project_name}}</strong>.</p>`
      },
      {
        id: "purchase_order",
        title: "Purchase Orders",
        subject: "Purchase Order #{{po_number}}",
        body: `<p>Dear Vendor,</p>
<p>Please accept Purchase Order <strong>#{{po_number}}</strong> for items specified in the attachment.</p>`
      },
      {
        id: "contract",
        title: "Contracts",
        subject: "Service Agreement Contract - {{company_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Attached is the drafted service agreement contract for your review and signature.</p>`
      },
      {
        id: "agreements",
        title: "Agreements",
        subject: "Partnership Agreement - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please find attached the signed Partnership Agreement document.</p>`
      },
      {
        id: "account_statement",
        title: "Account Statements",
        subject: "Monthly Statement of Account - {{month}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Attached is your account statement for the period <strong>{{month}}</strong>.</p>`
      },
      {
        id: "tax_docs",
        title: "Tax Documents",
        subject: "Annual Tax Form / Certificate",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your annual tax statement / Form 16 for financial year <strong>{{financial_year}}</strong> is attached.</p>`
      },
      {
        id: "service_renewal",
        title: "Service Renewal Notices",
        subject: "Service Renewal Notice for Account #{{acc_id}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Your service subscription is due for renewal on <strong>{{expiry_date}}</strong>.</p>`
      }
    ]
  },
  {
    category: "Marketing",
    items: [
      {
        id: "newsletter",
        title: "Newsletters",
        subject: "{{company_name}} Monthly Digest - {{month}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Check out our latest product updates, articles, and news for this month!</p>`
      },
      {
        id: "promotional",
        title: "Promotional Emails",
        subject: "Exclusive Offer for You, {{name}}! {{discount}} OFF",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Enjoy <strong>{{discount}}</strong> on all orders today using code <strong>{{promo_code}}</strong>!</p>`
      },
      {
        id: "discount_offer",
        title: "Discount Offers",
        subject: "Special {{discount_pct}} Discount Code Inside",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>As a valued customer, here is an exclusive discount code just for you: <strong>{{code}}</strong>.</p>`
      },
      {
        id: "product_launch",
        title: "Product Launch Announcements",
        subject: "Introducing {{product_name}} - The Future is Here!",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>We are thrilled to launch <strong>{{product_name}}</strong>! Discover how it can transform your workflow.</p>`
      },
      {
        id: "webinar_invitation",
        title: "Webinar Invitations",
        subject: "Join our Live Masterclass: {{topic}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Reserve your spot for our upcoming live webinar on <strong>{{topic}}</strong> on <strong>{{webinar_date}}</strong>.</p>`
      },
      {
        id: "event_invite_mktg",
        title: "Event Invitations",
        subject: "VIP Invitation to {{event_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>You are cordially invited to attend <strong>{{event_name}}</strong> at <strong>{{venue}}</strong>.</p>`
      },
      {
        id: "cust_feedback",
        title: "Customer Feedback Requests",
        subject: "How was your experience, {{name}}?",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>We'd love to hear your feedback on your recent purchase!</p>`
      },
      {
        id: "sub_renewal",
        title: "Subscription Renewal Emails",
        subject: "Your Subscription Expires Soon - Action Required",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Your subscription is set to expire on <strong>{{expiry_date}}</strong>. Renew today to keep your access uninterrupted.</p>`
      },
      {
        id: "payment_reminder_mktg",
        title: "Payment Reminder Emails",
        subject: "Friendly Reminder: Payment Due for {{invoice_id}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>This is a quick reminder regarding pending payment of <strong>{{amount}}</strong> due on <strong>{{due_date}}</strong>.</p>`
      }
    ]
  },
  {
    category: "General / Automated",
    items: [
      {
        id: "otp_email",
        title: "OTP Emails",
        subject: "Your Verification Code: {{otp}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Your One-Time Password (OTP) for verification is <strong>{{otp}}</strong>. Valid for 10 minutes.</p>`
      },
      {
        id: "account_verify",
        title: "Account Verification Emails",
        subject: "Verify Your Email Address",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Please click the link below to verify your account registration.</p>`
      },
      {
        id: "password_reset",
        title: "Password Reset Emails",
        subject: "Password Reset Request",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>We received a request to reset your password. Your reset token is <strong>{{reset_token}}</strong>.</p>`
      },
      {
        id: "reminder_email",
        title: "Reminder Emails",
        subject: "Reminder: {{event_title}} Scheduled for {{date}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Just a quick reminder about <strong>{{event_title}}</strong> happening tomorrow.</p>`
      },
      {
        id: "birthday_wishes",
        title: "Birthday Wishes",
        subject: "Happy Birthday {{name}}! 🎂🎉",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Wishing you a fantastic Birthday filled with joy and success! Have a great day ahead.</p>`
      },
      {
        id: "anniversary_wishes",
        title: "Work Anniversary Wishes",
        subject: "Happy {{years}} Year Work Anniversary, {{name}}!",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Congratulations on completing <strong>{{years}}</strong> years with our company! Thank you for your amazing work.</p>`
      },
      {
        id: "festival_greetings",
        title: "Festival Greetings",
        subject: "Season's Greetings & Happy Holidays from {{company_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Wishing you and your family a joyful holiday season and a prosperous New Year!</p>`
      },
      {
        id: "meeting_invitation",
        title: "Meeting Invitations",
        subject: "Meeting Invitation: {{topic}}",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>You are invited to a meeting on <strong>{{date}}</strong> at <strong>{{time}}</strong>. Topic: <strong>{{topic}}</strong>.</p>`
      },
      {
        id: "survey_invitation",
        title: "Survey Invitations",
        subject: "Share Your Thoughts with Us!",
        body: `<p>Hi <strong>{{name}}</strong>,</p>
<p>Help us improve by answering a quick 2-minute survey.</p>`
      },
      {
        id: "feedback_forms",
        title: "Feedback Forms",
        subject: "Feedback Request - {{event_name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please share your feedback regarding <strong>{{event_name}}</strong>.</p>`
      },
      {
        id: "attendance_report",
        title: "Attendance Reports",
        subject: "Monthly Attendance Summary - {{month}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Attached is your attendance record summary for the month of <strong>{{month}}</strong>.</p>`
      },
      {
        id: "payslip",
        title: "Payslips",
        subject: "Payslip for {{month}} - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>Please find attached your confidential Salary Payslip for the month of <strong>{{month}}</strong>.</p>`
      },
      {
        id: "bonus_letter",
        title: "Bonuses & Incentive Letters",
        subject: "Annual Performance Bonus Announcement - {{name}}",
        body: `<p>Dear <strong>{{name}}</strong>,</p>
<p>We are delighted to award you a performance bonus of <strong>{{bonus_amount}}</strong> for your outstanding efforts!</p>`
      }
    ]
  }
];
