import { listProjects, createProject } from '@/lib/projects';
import { validateProjectName, validateDisplayName } from '@/utils/validation';

export const dynamic = 'force-dynamic';

export async function GET() {
  const projects = listProjects();
  return Response.json(projects);
}

export async function POST(request: Request) {
  const body = await request.json();
  const { name, displayName, desc } = body;

  const nameResult = validateProjectName(name);
  if (!nameResult.valid) {
    return Response.json({ error: nameResult.error }, { status: 400 });
  }

  const displayNameResult = validateDisplayName(displayName);
  if (!displayNameResult.valid) {
    return Response.json({ error: displayNameResult.error }, { status: 400 });
  }

  const project = createProject(name, displayName, desc ?? '');
  return Response.json(project, { status: 201 });
}
