# AWS Deployment Guide - Foreman MCP Server

This guide documents the deployment of the Foreman MCP Server to AWS Fargate for production use.

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────────────────┐
│                           AWS Cloud                                     │
│                                                                         │
│  ┌─────────────┐      ┌──────────────────┐      ┌──────────────────┐   │
│  │   Lambda    │      │    ALB (API)    │      │    ECR          │   │
│  │ (Concierge) │─────►│                  │      │  (Container     │   │
│  └─────────────┘      │   Target Group   │      │   Registry)      │   │
│                      └────────┬─────────┘      └──────────────────┘   │
│                               │                                        │
│                               ▼                                        │
│                      ┌──────────────────┐                             │
│                      │  ECS Fargate     │                             │
│                      │  (MCP Server)    │                             │
│                      │  Container       │                             │
│                      │  :8001           │                             │
│                      └──────────────────┘                             │
│                                                                         │
└─────────────────────────────────────────────────────────────────────────┘
```

## Prerequisites

- AWS CLI configured with appropriate credentials
- Docker installed locally
- AWS account with permissions for:
  - ECR (Elastic Container Registry)
  - ECS (Elastic Container Service)
  - IAM (Roles and Policies)
  - VPC (Networking)

---

## Step 1: Build Docker Image

### 1.1 Create ECR Repository

```bash
# Create ECR repository for MCP Server
aws ecr create-repository \
    --repository-name foreman-mcp-server \
    --region us-east-1 \
    --image-scanning-configuration scanOnPush=true \
    --encryption-configuration encryptionType=KMS
```

### 1.2 Authenticate Docker to ECR

```bash
# Get ECR authorization token
aws ecr get-login-password --region us-east-1 | docker login \
    --username AWS \
    --password-stdin <account-id>.dkr.ecr.us-east-1.amazonaws.com
```

### 1.3 Build and Tag Image

```bash
# Build the Docker image
docker build -f Dockerfile.mcp -t foreman-mcp-server:latest .

# Tag for ECR
docker tag foreman-mcp-server:latest \
    <account-id>.dkr.ecr.us-east-1.amazonaws.com/foreman-mcp-server:latest
```

---

## Step 2: Push to ECR

```bash
# Push image to ECR
docker push <account-id>.dkr.ecr.us-east-1.amazonaws.com/foreman-mcp-server:latest
```

---

## Step 3: Create ECS Cluster

### 3.1 Create VPC (if not exists)

```bash
# Create VPC
aws ec2 create-vpc \
    --cidr-block 10.0.0.0/16 \
    --tag-specifications 'ResourceType=vpc,Tags=[{Key=Name,Value=foreman-vpc}]'

VPC_ID=<vpc-id>
```

### 3.2 Create Subnets

```bash
# Create public subnets
aws ec2 create-subnet \
    --vpc-id $VPC_ID \
    --cidr-block 10.0.1.0/24 \
    --availability-zone us-east-1a \
    --tag-specifications 'ResourceType=subnet,Tags=[{Key=Name,Value=foreman-subnet-1a}]'

aws ec2 create-subnet \
    --vpc-id $VPC_ID \
    --cidr-block 10.0.2.0/24 \
    --availability-zone us-east-1b \
    --tag-specifications 'ResourceType=subnet,Tags=[{Key=Name,Value=foreman-subnet-1b}]'
```

### 3.3 Create Internet Gateway

```bash
# Create and attach IGW
aws ec2 create-internet-gateway \
    --tag-specifications 'ResourceType=internet-gateway,Tags=[{Key=Name,Value=foreman-igw}]'

# Note: Attach IGW to VPC (requires IGW_ID)
```

### 3.4 Create ECS Cluster

```bash
# Create ECS cluster
aws ecs create-cluster \
    --cluster-name foreman-mcp-cluster \
    --cluster-configuration \
        "executeCommandConfiguration={logging=DEFAULT}" \
    --region us-east-1
```

---

## Step 4: Create Task Definition

### 4.1 Create IAM Task Role

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Principal": {
        "Service": "ecs-tasks.amazonaws.com"
      },
      "Action": "sts:AssumeRole",
      "Condition": {}
    }
  ]
}
```

Save as `task-role.json` and create:

```bash
aws iam create-role \
    --role-name foreman-mcp-task-role \
    --assume-role-policy-document file://task-role.json
```

### 4.2 Create Task Definition

Create `mcp-task-definition.json`:

```json
{
  "family": "foreman-mcp-server",
  "networkMode": "awsvpc",
  "requiresCompatibilities": ["FARGATE"],
  "cpu": "256",
  "memory": "512",
  "executionRoleArn": "arn:aws:iam::<account-id>:role/ecsTaskExecutionRole",
  "taskRoleArn": "arn:aws:iam::<account-id>:role/foreman-mcp-task-role",
  "containerDefinitions": [
    {
      "name": "mcp-server",
      "image": "<account-id>.dkr.ecr.us-east-1.amazonaws.com/foreman-mcp-server:latest",
      "essential": true,
      "portMappings": [
        {
          "containerPort": 8001,
          "protocol": "tcp"
        }
      ],
      "environment": [
        {
          "name": "MCP_TRANSPORT",
          "value": "sse"
        }
      ],
      "logConfiguration": {
        "logDriver": "awslogs",
        "options": {
          "awslogs-group": "/ecs/foreman-mcp-server",
          "awslogs-region": "us-east-1",
          "awslogs-stream-prefix": "ecs"
        }
      },
      "healthCheck": {
        "command": [
          "CMD-SHELL",
          "curl -f http://localhost:8001/health || exit 1"
        ],
        "interval": 30,
        "timeout": 10,
        "retries": 3,
        "startPeriod": 60
      }
    }
  ]
}
```

Register the task definition:

```bash
aws ecs register-task-definition \
    --cli-input-json file://mcp-task-definition.json \
    --region us-east-1
```

---

## Step 5: Create ECS Service

### 5.1 Create Security Group

```bash
# Create security group for MCP Server
aws ec2 create-security-group \
    --group-name foreman-mcp-sg \
    --description "Security group for Foreman MCP Server" \
    --vpc-id $VPC_ID

# Add inbound rule for MCP (port 8001)
aws ec2 authorize-security-group-ingress \
    --group-id <sg-id> \
    --protocol tcp \
    --port 8001 \
    --cidr 10.0.0.0/16
```

### 5.2 Create Service

```bash
aws ecs create-service \
    --cluster foreman-mcp-cluster \
    --service-name foreman-mcp-service \
    --task-definition foreman-mcp-server:1 \
    --launch-type FARGATE \
    --desired-count 2 \
    --network-configuration \
        "awsvpcConfiguration={subnets=[<subnet-1a-id>,<subnet-1b-id>],securityGroups=[<sg-id>],assignPublicIp=ENABLED}" \
    --loadBalancers \
        "[{targetGroupArn=<target-group-arn>,containerName=mcp-server,containerPort=8001}]" \
    --region us-east-1
```

---

## Step 6: Set Up Application Load Balancer (Optional)

### 6.1 Create Target Group

```bash
aws elbv2 create-target-group \
    --name foreman-mcp-tg \
    --protocol HTTP \
    --port 8001 \
    --vpc-id $VPC_ID \
    --target-type ip \
    --health-check-path /health \
    --health-check-interval-seconds 30 \
    --healthy-threshold-count 2 \
    --unhealthy-threshold-count 3
```

### 6.2 Create ALB

```bash
# Create ALB
aws elbv2 create-load-balancer \
    --name foreman-mcp-alb \
    --scheme internet-facing \
    --type application \
    --subnets [<subnet-1a-id>,<subnet-1b-id>] \
    --security-groups [<sg-id>]
```

### 6.3 Create Listener

```bash
aws elbv2 create-listener \
    --load-balancer-arn <alb-arn> \
    --protocol HTTP \
    --port 80 \
    --default-actions Type=forward,TargetGroupArn=<target-group-arn>
```

---

## Step 7: Environment Variables

Set the following in ECS Task Definition:

| Variable        | Description    | Example     |
| --------------- | -------------- | ----------- |
| `MCP_TRANSPORT` | Transport type | `sse`       |
| `AWS_REGION`    | AWS region     | `us-east-1` |
| `LOG_LEVEL`     | Logging level  | `INFO`      |

For database connections or external APIs:

| Variable         | Description                  |
| ---------------- | ---------------------------- |
| `GARAGE_API_URL` | Garage management system URL |
| `GARAGE_API_KEY` | API key for garage system    |

---

## Step 8: Testing

### 8.1 Check Service Status

```bash
# Describe service
aws ecs describe-services \
    --cluster foreman-mcp-cluster \
    --services foreman-mcp-service \
    --region us-east-1
```

### 8.2 Test MCP Endpoint

```bash
# Get service endpoint
ENDPOINT=$(aws ecs describe-services \
    --cluster foreman-mcp-cluster \
    --services foreman-mcp-service \
    --query 'services[0].loadBalancers[0].dnsName' \
    --output text)

# Test health endpoint
curl http://$ENDPOINT:8001/health
```

---

## Step 9: Monitoring

### 9.1 CloudWatch Logs

Logs are automatically sent to CloudWatch via the `logConfiguration` in the task definition.

View logs:

```bash
aws logs tail /ecs/foreman-mcp-server --follow
```

### 9.2 ECS Events

```bash
aws ecs describe-services \
    --cluster foreman-mcp-cluster \
    --services foreman-mcp-service \
    --query 'services[0].events[]' \
    --output table
```

---

## Step 10: Scaling

### 10.1 Auto Scaling

```bash
# Create scaling target
aws application-autoscaling put-scaling-policy \
    --policy-name foreman-mcp-cpu-scaling \
    --resource-type service \
    --service-namespace ecs \
    --scalable-dimension ecs:service:DesiredCount \
    --target-value 70 \
    --predefined-metric-specification MetricType=ECSServiceAverageCPUUtilization
```

---

## Troubleshooting

### Container Won't Start

1. Check CloudWatch logs for errors
2. Verify task definition has correct image URI
3. Ensure security groups allow outbound for ECR

### Health Check Failing

1. Verify the container port matches (8001)
2. Check if the MCP server starts correctly
3. Review health check command

### Can't Connect to MCP

1. Verify ALB target group is healthy
2. Check security group inbound rules
3. Verify network connectivity between Lambda and Fargate

---

## Cost Estimation

| Resource                                 | Monthly Estimate (us-east-1) |
| ---------------------------------------- | ---------------------------- |
| ECS Fargate (2 tasks, 0.25 vCPU, 0.5 GB) | ~$15/month                   |
| ECR Storage                              | ~$1/month                    |
| ALB                                      | ~$16/month                   |
| CloudWatch Logs                          | ~$5/month                    |
| **Total**                                | ~$37/month                   |

---

## Next Steps

1. **Connect Lambda to Fargate**: Update the Lambda function to call the Fargate MCP Server endpoint
2. **Set Up CI/CD**: Integrate with CodePipeline for automated deployments
3. **Add WAF**: Protect ALB with AWS WAF
4. **Enable VPC Flow Logs**: For network security monitoring

---

## Rollback Procedure

```bash
# Update service to previous task definition
aws ecs update-service \
    --cluster foreman-mcp-cluster \
    --service-name foreman-mcp-service \
    --task-definition foreman-mcp-server:<previous-version> \
    --force-new-deployment
```
