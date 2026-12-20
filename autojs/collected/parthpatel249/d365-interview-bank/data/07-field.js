T({id:"field-service",code:"FSV",name:"Field Service",blurb:"Work orders, scheduling, resources, assets, agreements, inventory and mobile."},[
["E","What is Dynamics 365 Field Service, and what is the core end-to-end flow?",
`Field Service manages on-site service work: installations, repairs and maintenance.

Core flow:
1. A need arises: a case, a customer call, an agreement or an IoT alert.
2. A **work order** is created with incident type, products, services and tasks.
3. A **resource requirement** is generated and the job is **scheduled** to a technician on the schedule board.
4. The technician receives the **booking** on the mobile app, travels, performs tasks, records time and parts.
5. The work order is **completed**, reviewed and **posted**, and invoicing happens in CRM or ERP.`],
["E","What are the main components of a work order?",
`- **Work order type** (installation, repair, maintenance) and **priority**.
- **Service account** (where the work happens) and **billing account**.
- **Primary incident type**: the problem or job.
- **Service tasks**: checklist steps.
- **Products**: parts used.
- **Services**: labour billed.
- **Resource requirement**: duration, skills, time window, territory.
- **Bookings**: scheduled resources.
- **Customer asset** being serviced.

Most of this is filled automatically from the incident type.`],
["E","What is an incident type, and why is it important?",
`An incident type is a template for a common job, such as "AC unit not cooling". It defines:
- Estimated duration.
- Required **characteristics** (skills).
- Default **service tasks**, **products** and **services**.
- Optional **inspections** (questionnaires).

When added to a work order, it fills all these details. Good incident type design means consistent work orders, accurate scheduling durations and better reporting on job types. It's one of the first things I design with the client.`],
["E","What types of bookable resources exist?",
`- **User**: an internal technician with a Dynamics licence.
- **Contact**: an external contractor (subcontractor technician).
- **Account**: a subcontracting company.
- **Equipment**: tools or vehicles.
- **Crew**: a group of resources scheduled together.
- **Facility** and **facility equipment**: rooms, bays or locations where work happens.
- **Pool**: a group of interchangeable resources, scheduled before individuals are chosen.

Each resource has working hours, territory, characteristics and role.`],
["E","What is the schedule board?",
`The schedule board is the dispatcher's main tool. It shows resources on a timeline with their bookings, and unscheduled requirements in the bottom pane.

Dispatchers can:
- Drag a requirement onto a resource.
- Use **Book** (schedule assistant) to find available, qualified resources.
- See resources on a **map** and travel time.
- Filter by territory, skills, role.
- Create multiple tabs per team or region.

Booking statuses are shown with colours.`],
["E","Explain the difference between work order system statuses and booking statuses.",
`**Work order system status**: Unscheduled → Scheduled → In Progress → Completed → Posted (or Canceled). Describes the whole job.

**Booking status**: Scheduled, Traveling, In Progress, On Break, Completed, Canceled. Describes each technician visit. A work order can have several bookings.

Booking status changes update the work order status automatically: the first booking moving to Traveling or In Progress sets the work order to In Progress. Custom booking statuses can map to field service statuses.`],
["M","What are resource requirements, and how does the schedule assistant work?",
`A **resource requirement** describes what's needed to do the job: duration, time window, location, territory, characteristics, role and number of resources.

The **schedule assistant** searches for resources that:
- Are in the right territory.
- Have the required characteristics and proficiency.
- Are available in the time window, considering working hours and existing bookings.
- Are close by, using travel time.

It ranks results and the dispatcher books with one click. It works from the schedule board and from the work order.`],
["M","How do characteristics, proficiency, roles and territories affect scheduling?",
`- **Characteristics**: skills or certifications, such as "Gas Safe certified", with a **proficiency** rating.
- **Roles**: job role (technician, engineer) also used for pricing.
- **Territories**: service areas. Accounts are linked to territories; resources are linked to territories they cover.
- **Organisational units**: group resources by location or department, often with a start location.

Requirements specify the needed values and the schedule assistant filters resources accordingly. Missing or outdated characteristic data is a common reason the "right" technician doesn't appear in search results.`],
["M","What are customer assets and functional locations?",
`- **Customer asset**: equipment at the customer site, such as a boiler with serial number. Assets can have parent/child hierarchies (unit → components). Work orders link to assets, building a service history.
- **Functional location**: a place in a site hierarchy, such as Building A → Floor 2 → Plant room. Assets are installed at locations.

Benefits: technicians see the asset's history, and the business can report on failures by asset type. Assets can be created automatically when a product is used on a work order.`],
["M","What are agreements in Field Service?",
`Agreements automate recurring service:
- **Booking setups**: generate work orders on a schedule (quarterly maintenance) with incident types, products and services.
- **Invoice setups**: generate invoices on a schedule.
- **Agreement price list** applies to generated work orders.
- Start and end dates, with renewal.

Booking dates are generated in advance, and work orders are created a set number of days before the date. This is the main tool for preventive maintenance contracts.`],
["M","How does inventory management work in Field Service?",
`- **Warehouses**: physical warehouses and technician vans (truck stock).
- **Inventory adjustments** and **transfers** between warehouses.
- **Product usage** on work orders deducts stock from the technician's warehouse when used.
- **Purchase orders** to buy parts from vendors, with receipts.
- **RMA** (return merchandise authorisation): customer returns.
- **RTV** (return to vendor).

Many clients keep inventory in ERP and integrate stock levels instead of using Field Service inventory. I clarify the system of record early.`],
["M","What is the Field Service mobile app, and how does offline work?",
`The Field Service mobile app is a model-driven app built on Power Apps for technicians. They can see bookings, update status, complete tasks and inspections, add products, capture photos and signatures, and use maps.

**Offline**: an **offline profile** defines which tables and rows (for example bookings for the next 7 days and related records) download to the device. Changes sync when connectivity returns.

Design tips: keep the offline profile lean for sync speed, test on real devices in low-coverage areas, and design forms for mobile use.`],
["M","When would you recommend Resource Scheduling Optimization (RSO) versus manual scheduling?",
`- **Manual scheduling** with the schedule board and schedule assistant: suits small teams, complex judgement calls, or few jobs per day.
- **RSO**: automatically schedules many requirements based on goals (minimise travel, maximise utilisation, respect priorities and time windows). Suits large technician teams and high job volumes.

RSO needs good data: accurate durations, skills, working hours and locations. I'd usually start manual, improve the data, and then introduce optimisation in a later phase.`],
["M","How are time entries, pricing and billing handled on a work order?",
`- **Price list** on the work order sets prices for products and services (from agreement, account or work order type).
- **Services** are billed based on duration, with **minimum charge** and rounding options.
- **Time entries** capture the technician's time (working, travel, break), useful for payroll and utilisation.
- **Work order products** mark items as estimate or used, and billable or not.
- When posted, an invoice can be generated in CRM or the data is sent to ERP.

I clarify with finance which system invoices and how warranty work is handled.`],
["H","An HVAC company has quarterly preventive maintenance for 2,000 customers. Design it.",
`- **Customer assets** for each unit, with functional locations for multi-site customers.
- **Agreements** per customer with a **booking setup** recurring quarterly, incident type "PM Service", linked assets and agreement price list.
- **Generate work orders** a few weeks in advance so dispatch can plan.
- **Scheduling**: group by territory; use RSO or bulk scheduling to minimise travel.
- **Customer notification**: email or SMS confirming the appointment.
- **Mobile**: technicians complete inspection checklists; failed checks create follow-up work orders.
- **Reporting**: completion rate, overdue PMs, asset failure rates.`,"S"],
["H","Technicians work in rural areas with poor connectivity. What do you design for?",
`- **Offline profile** that includes bookings for the next few days, related work orders, assets, incident types, products and knowledge articles.
- Lean forms and only essential tables to keep sync fast.
- Photos and signatures stored offline and synced later; set image size limits.
- Business rules and logic that run offline; avoid server-only lookups the technician needs on site.
- Train technicians to sync before leaving Wi-Fi.
- **Test** in airplane mode and on low-end devices.
- Monitor sync errors from the admin side.`,"S"],
["H","A customer case needs a field visit. How do you connect Customer Service and Field Service?",
`- Use **Convert to work order** on the case: creates a work order linked to the case with customer, asset and incident type.
- The case stays open while the visit happens; the work order status shows on the case.
- When the work order completes, a flow updates the case and notifies the agent or resolves it automatically if appropriate.
- Agents see technician notes and booking status on the case timeline.

I'd define which team owns customer communication during the visit, so the customer isn't contacted twice.`,"S"],
["H","Emergency jobs must be scheduled within 2 hours and can bump planned work. How do you handle it?",
`- **Priority** "Emergency" on work order and requirement, with a short time window.
- Dispatchers use a **schedule board tab** filtered to emergencies, or RSO with priority settings.
- Schedule assistant finds the nearest qualified technician; dispatcher reschedules the bumped booking and the system notifies the affected customer.
- An SLA or time-to-arrive KPI tracks the 2-hour commitment.
- Technician gets a push notification on the mobile app.
- Report on how often planned jobs were bumped, to balance capacity.`,"S"],
["H","The client wants IoT sensors to trigger maintenance automatically. How would you design it?",
`Using **Connected Field Service**:
1. Devices send telemetry to **Azure IoT Hub**.
2. Rules detect thresholds (temperature too high) and create **IoT alerts** in Dynamics 365, linked to the customer asset.
3. Alerts can be reviewed by a service agent or automatically converted to cases or **work orders** with the right incident type.
4. Technicians may first try remote fixes (reboot commands) before dispatch.
5. Repeat alerts are grouped to avoid duplicate work orders.

Functional work: define thresholds, alert-to-work-order rules, and who reviews alerts.`,"S"],
["H","Parts and invoicing are managed in ERP. How do you integrate Field Service?",
`- **System of record**: ERP owns products, stock and invoices; Field Service owns work orders and bookings.
- **Products**: sync from ERP to Dataverse.
- **Stock**: real-time lookup through virtual tables or a periodic sync of technician van stock.
- **Usage**: when a work order product is marked Used, send consumption to ERP.
- **Invoicing**: when the work order is Posted, send billable lines to ERP to create the invoice.
- For D365 Finance & Supply Chain, use **dual-write** and the Field Service integration.

Integration tests cover partial deliveries, returns, warranty jobs and errors.`,"S"]
]);
