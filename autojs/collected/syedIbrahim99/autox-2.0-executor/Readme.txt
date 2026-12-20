######## Agent creation ########

#Trigger command:

curl -X POST http://10.0.0.131:31467/deploy-agent   -H "Content-Type: application/json"   -d '{
    "AGENT_NAME": "scenario-01-salesforce-simple-agent",
    "AGENT_ENDPOINT": "http://10.0.0.100:8082/artifactory/autox-agents-2.0-dev/scenario_01_salesforce_simple_agent-0.1.0-py3-none-any.whl"
  }'

## Response got from health check:

{"deployed_url":"http://autox:JWT_REDACTED_PUBLIC_ARCHIVE@10.0.0.100:8082/artifactory/autox-agents-2.0-dev/scenario_01_salesforce_simple_agent-0.1.0-py3-none-any.whl","executed_command":"scenario_01_salesforce_simple_agent","k8s_agent_name":"scenario-01-salesforce-simple-agent","original_agent_name":"scenario-01-salesforce-simple-agent","service_endpoint":"http://scenario-01-salesforce-simple-agent-svc.autox-v2-exec.svc.cluster.local:8080","status":"success"}

######## Agent Deletion ########

#Trigger command:

curl -X POST http://10.0.0.131:31467/delete-agent    -H "Content-Type: application/json"    -d '{
    "AGENT_NAME": "scenario-01-salesforce-simple-agent"
  }'

## Response got after deletion:

{"k8s_agent_name":"scenario-01-salesforce-simple-agent","message":"Agent 'scenario-01-salesforce-simple-agent' and its service were successfully deleted.","status":"success"}
