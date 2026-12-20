# BDRIS Auto-fill Assistant

A professional browser extension that automatically fills birth registration forms for the Bangladesh Birth and Death Registration Information System (BDRIS).

## 🌟 Features

### 🎯 Dual Interface Modes
- **Popup Mode** - Compact interface for quick access  
- **Sidebar Mode** - Expanded interface like browser inspect panel

### ✨ Core Features
- **Auto Form Fill** - Automatically fills the BDRIS birth registration form  
- **Data Storage** - Save and restore user preferences  
- **Bangla Language Support** - Full Bangla interface  
- **Real-time Progress** - Track form filling progress  
- **Error Handling** - Smart detection and resolution of issues

### 🎨 User Interface
- **Professional Design** - Modern and user-friendly interface  
- **Responsive Layout** - Works on all devices  
- **Mode Switching** - Easily switch between popup and sidebar  
- **Accessibility** - Friendly for differently-abled users

### ⚙️ Advanced Features
- **Backup & Restore** - Export/import settings  
- **Statistics Dashboard** - Usage analytics  
- **Customization** - User-configurable settings  
- **Debug Mode** - Detailed logs for developers

## 📦 Installation

### For Chrome/Edge:

1. **Enable Developer Mode:**
   - Chrome: Go to `chrome://extensions/`  
   - Edge: Go to `edge://extensions/`  
   - Enable "Developer mode"

2. **Load the Extension:**
   - Click "Load unpacked"
   - Select this project's folder

3. **Activate the Extension:**
   - Find BDRIS Auto-fill Assistant in the extension list
   - Click "Enable"

### For Firefox:

1. Go to `about:debugging`  
2. Click on **"This Firefox"**  
3. Click **"Load Temporary Add-on"**  
4. Select the `manifest.json` file

## 🚀 Usage Guide

### Initial Setup:

1. **Visit the BDRIS Website:**
   ```
   https://bdris.gov.bd
   ```

2. **Go to the Birth Registration Form:**
   - Click the "Birth Registration" menu
   - Open the new registration form

3. **Use the Extension:**
   - Click the extension icon in the browser toolbar
   - Select necessary info:
     - Gender (Male/Female/Third Gender)
     - Birth Serial Number (1–20)
     - Village (select from list)

4. **Fill the Form:**
   - Click the "Fill Form" button
   - Watch the auto-fill process in real-time

## 🏗️ Project Structure

```
Autofill-BRapplication/
├── manifest.json
├── background.js
├── content.js
├── popup/
│   ├── popup.html
│   ├── popup.js
│   └── popup.css
├── icons/
├── styles/
└── auto.js
```

## 🧪 Development

### Requirements:
- Chrome/Edge/Firefox browser
- Text editor (e.g., VS Code)

### Steps:
```bash
git clone https://github.com/emonbaluahat/Autofill-BRapplication.git
cd Autofill-BRapplication
# Load as unpacked extension in browser
```

### Tips:
- Reload the extension after any code changes
- Use `console.log()` for debugging
- Test on `https://bdris.gov.bd`

## 📊 Privacy & Security

- ✅ No personal data is collected
- ✅ Runs entirely in your browser
- ✅ Open source and customizable

## 🙋 FAQ

**Q:** Does this work offline?  
**A:** No, it requires the live BDRIS form.

**Q:** Is this officially from the government?  
**A:** No. This is an independent helper tool created for efficiency.

## 🤝 Contribution

Pull requests are welcome!  
Feel free to open an [issue](https://github.com/emonbaluahat/Autofill-BRapplication/issues) or suggest improvements.

## 📄 License

This project is licensed under the MIT License.

---

Made with ❤️ by [Brock @ 02No Balua Union Digital Centre](https://github.com/emonbaluahat)
