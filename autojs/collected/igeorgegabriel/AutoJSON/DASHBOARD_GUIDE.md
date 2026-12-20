# AutoJSON Dashboard Guide

## 🎯 Quick Start (3 Steps!)

### Step 1: Run Setup (First Time Only)
```
Double-click: SETUP.bat
```
This will:
- ✅ Check Python installation
- ✅ Create virtual environment
- ✅ Install all dependencies
- ✅ Run tests to verify
- ⏱️ Takes ~2-3 minutes

### Step 2: Start Dashboard
```
Double-click: START_DASHBOARD.bat
```
The dashboard will open automatically in your browser!

### Step 3: Add Your Project
1. Enter project name (e.g., "My Web App")
2. Enter project path (e.g., `C:\projects\myapp`)
3. Click "Add Project"
4. Click "Start Service"

**Done! AutoJSON is now monitoring your project!**

---

## 📊 Dashboard Features

### 1. Service Control
- **▶ Start Service** - Start error aggregation
- **⏹ Stop Service** - Stop error aggregation
- **🔄 Restart** - Restart the service
- **🌐 Open Browser** - View API documentation

### 2. Project Management
- **Add Projects** - Monitor multiple projects
- **Switch Active Project** - Change which project is monitored
- **Open Folder** - Quick access to project directory
- **Remove Project** - Delete project from list

### 3. Real-Time Statistics
- Frontend Errors count
- Backend Errors count
- Critical (Crash) errors count
- Active Projects count

### 4. Quick Actions
- **📄 View Debug Context** - Open `.autojson_debug_context.json`
- **⚙️ Edit Config** - Open `.autojson_filter_config.json`
- **🧪 Run Tests** - Verify system is working
- **📚 Documentation** - Open guides

### 5. System Logs
- Real-time monitoring of all operations
- Color-coded messages (Info/Success/Error)
- Clear logs button

---

## 🗂️ File Structure

```
AutoJSON/
├── SETUP.bat                    ← RUN THIS FIRST
├── START_DASHBOARD.bat          ← Start dashboard
├── START_SERVICE.bat            ← Start service only
│
├── dashboard/
│   ├── index.html              ← Dashboard UI
│   └── dashboard_api.py        ← Dashboard backend
│
├── autojson_core/              ← Core system
├── tests/                       ← 87 tests
└── venv/                        ← Created by SETUP.bat
```

---

## 📖 Usage Workflows

### Workflow 1: Daily Development

```
1. Double-click: START_DASHBOARD.bat
2. Dashboard opens → Click "Start Service"
3. Code as usual
4. Check dashboard for errors
5. Ask LLM: "Read .autojson_debug_context.json and fix top 3 errors"
```

### Workflow 2: Multiple Projects

```
1. Open dashboard
2. Add Project: "Frontend App" → C:\projects\frontend
3. Add Project: "Backend API" → C:\projects\backend
4. Switch between projects using "Activate" button
5. Each project has its own .autojson_debug_context.json
```

### Workflow 3: Service Only (No Dashboard)

```
1. Double-click: START_SERVICE.bat
2. Service runs at http://localhost:9000
3. Check errors manually in .autojson_debug_context.json
4. Press Ctrl+C to stop
```

---

## 🎨 Dashboard Screenshot

```
┌─────────────────────────────────────────────────────────┐
│          🎯 AutoJSON Dashboard                          │
│     Local error aggregation system for LLM debugging    │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│ 🟢 Service Status: Running                              │
│ ▶ Start  ⏹ Stop  🔄 Restart  🌐 Open Browser          │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│ 📊 Statistics                                           │
│  ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌─────────┐      │
│  │   5     │ │    3    │ │    2    │ │    2    │      │
│  │Frontend │ │ Backend │ │Critical │ │Projects │      │
│  └─────────┘ └─────────┘ └─────────┘ └─────────┘      │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│ 📁 Project Management                                   │
│                                                          │
│ Add New Project:                                        │
│ ┌─────────────────────────────┐                        │
│ │ Project Name: My Web App    │                        │
│ └─────────────────────────────┘                        │
│ ┌─────────────────────────────────────────┐            │
│ │ Path: C:\projects\myapp                 │            │
│ └─────────────────────────────────────────┘            │
│ [➕ Add Project]                                        │
│                                                          │
│ Your Projects:                                          │
│ ┌─────────────────────────────────────────────────────┐│
│ │ ✅ My Web App                                       ││
│ │    C:\projects\myapp                                ││
│ │    [✓ Active] [📂 Open] [✕]                        ││
│ └─────────────────────────────────────────────────────┘│
└─────────────────────────────────────────────────────────┘
```

---

## 🔧 Configuration

### Where AutoJSON Places Files

For each project, AutoJSON creates files in **your project directory**:

```
Your Project Directory/
├── .autojson_debug_context.json    ← Error database (auto-created)
└── .autojson_filter_config.json    ← Filter settings (optional)
```

**Example:**
If you add project path `C:\projects\myapp`, files will be:
- `C:\projects\myapp\.autojson_debug_context.json`
- `C:\projects\myapp\.autojson_filter_config.json`

### Creating Filter Config

Dashboard → Quick Actions → "⚙️ Edit Config"

Or manually create `.autojson_filter_config.json` in your project:

```json
{
  "frontend": {
    "domain_whitelist": ["localhost", "yourdomain.com"],
    "path_whitelist": ["/src/", "/app/"],
    "severity_threshold": "warning",
    "message_blacklist": [
      "ResizeObserver loop",
      "chrome-extension://"
    ]
  },
  "backend": {
    "status_code_threshold": 400,
    "endpoint_whitelist": ["/api/"],
    "endpoint_blacklist": ["/health", "/metrics"],
    "module_whitelist": ["app.", "src."],
    "message_blacklist": [
      "Client disconnected"
    ]
  }
}
```

---

## 🛠️ Troubleshooting

### Problem: SETUP.bat fails

**Solution:**
1. Check Python is installed: `python --version`
2. Must be Python 3.10 or higher
3. Make sure "Add Python to PATH" was checked during installation
4. Restart terminal/command prompt

### Problem: Dashboard won't open

**Solution:**
1. Make sure you ran `SETUP.bat` first
2. Check if port 9001 is available
3. Look for error messages in the console window
4. Try running manually:
   ```
   cd C:\Users\george.gabrielujai\Documents\AutoJSON
   venv\Scripts\activate
   python dashboard\dashboard_api.py
   ```

### Problem: Service won't start

**Solution:**
1. Check if port 9000 is available
2. Make sure no other AutoJSON instance is running
3. Click "Stop Service" first, then "Start Service"
4. Check system logs in dashboard

### Problem: "Project not found" error

**Solution:**
1. Make sure the project path exists
2. Use absolute path (e.g., `C:\projects\myapp`, not `.\myapp`)
3. Don't include `.autojson_debug_context.json` in the path
4. Path should be the root directory of your project

### Problem: Chrome extension not capturing errors

**Solution:**
1. Make sure extension is installed and enabled
2. Check extension has permission for `localhost`
3. Verify service is running (green indicator in dashboard)
4. Check browser console for extension errors

---

## 🚀 Advanced Usage

### Running Without Dashboard

Start service manually:
```batch
cd C:\Users\george.gabrielujai\Documents\AutoJSON
venv\Scripts\activate
python -m uvicorn autojson_core.main:app --port 9000
```

### Multiple AutoJSON Instances

Run different ports for different projects:
```batch
:: Project 1 on port 9000
python -m uvicorn autojson_core.main:app --port 9000

:: Project 2 on port 9002
python -m uvicorn autojson_core.main:app --port 9002
```

Update Chrome extension to send to different port.

### Command Line Tools

```batch
:: Run tests
cd C:\Users\george.gabrielujai\Documents\AutoJSON
venv\Scripts\activate
pytest tests/ -v

:: Check service status
curl http://localhost:9000/

:: View errors
curl http://localhost:9000/context

:: Reload config
curl -X POST http://localhost:9000/reload-config
```

---

## 📊 Dashboard URLs

- **Dashboard UI:** http://localhost:9001/dashboard
- **Dashboard API:** http://localhost:9001
- **AutoJSON Service:** http://localhost:9000
- **API Documentation:** http://localhost:9000/docs

---

## 🎯 Best Practices

### 1. One Project at a Time
- Only one project can be "active" at a time
- Service monitors the active project's directory
- Switch projects using "Activate" button

### 2. Project Organization
```
C:\projects\
├── myapp\                          ← Add this as project
│   ├── src\
│   ├── .autojson_debug_context.json
│   └── .autojson_filter_config.json
│
├── another-app\                    ← Add this as project
│   ├── app\
│   ├── .autojson_debug_context.json
│   └── .autojson_filter_config.json
```

### 3. Chrome Extension Setup
- Install once, works for all projects
- Automatically sends errors to localhost:9000
- Enable for localhost and your dev domains

### 4. Viewing Errors with LLM
```
"Read C:\projects\myapp\.autojson_debug_context.json
and fix the top 3 errors by impact_score"
```

### 5. Regular Maintenance
- Clear old errors periodically (delete .autojson_debug_context.json)
- Update filters as you learn which errors are noise
- Run tests occasionally to verify system health

---

## 📝 Quick Reference

### Common Commands

| Action | Command |
|--------|---------|
| First time setup | Double-click `SETUP.bat` |
| Start dashboard | Double-click `START_DASHBOARD.bat` |
| Start service only | Double-click `START_SERVICE.bat` |
| Run tests | Dashboard → Quick Actions → "Run Tests" |
| View errors | Dashboard → Quick Actions → "View Debug Context" |
| Edit filters | Dashboard → Quick Actions → "Edit Config" |

### File Locations

| File | Location |
|------|----------|
| Error database | `{project_path}\.autojson_debug_context.json` |
| Filter config | `{project_path}\.autojson_filter_config.json` |
| Dashboard | `AutoJSON\dashboard\index.html` |
| Documentation | `AutoJSON\HOW_TO_OPERATE.md` |

---

## ✅ System Requirements

- ✅ Windows 10/11 (or Windows Server)
- ✅ Python 3.10 or higher
- ✅ Chrome browser (for frontend error capture)
- ✅ 100 MB free disk space
- ✅ Internet connection (for initial setup only)

---

## 🤝 Getting Help

1. **Dashboard logs** - Check the log panel for errors
2. **Documentation** - Read `HOW_TO_OPERATE.md`
3. **Test the system** - Dashboard → Run Tests
4. **GitHub Issues** - https://github.com/igeorgegabriel/AutoJSON/issues

---

## 🎉 You're All Set!

**Next steps:**
1. ✅ Run `SETUP.bat` (if you haven't)
2. ✅ Double-click `START_DASHBOARD.bat`
3. ✅ Add your first project
4. ✅ Click "Start Service"
5. ✅ Start debugging with LLMs!

**Happy debugging! 🚀**
