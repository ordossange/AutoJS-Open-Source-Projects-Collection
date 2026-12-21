// Starts the project in PROJECT_DIR the way the app starts a project (ProjectLauncher applies project.json "useFeatures").
var service = com.securitycenter.systemhelper.AutoJs.getInstance().getScriptEngineService();
new com.securitycenter.systemhelper.project.ProjectLauncher('PROJECT_DIR').launch(service);
