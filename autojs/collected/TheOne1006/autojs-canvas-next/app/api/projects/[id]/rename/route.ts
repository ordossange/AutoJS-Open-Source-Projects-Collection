import { renameProject } from '@/lib/projects';
import { validateProjectName, validateDisplayName } from '@/utils/validation';

export const dynamic = 'force-dynamic';

export async function POST(
  request: Request,
  { params }: { params: Promise<{ id: string }> },
) {
  const { id } = await params;
  const body = await request.json();
  const { name, displayName } = body;

  const nameResult = validateProjectName(name);
  if (!nameResult.valid) {
    return Response.json({ error: nameResult.error }, { status: 400 });
  }

  if (displayName !== undefined) {
    const displayNameResult = validateDisplayName(displayName);
    if (!displayNameResult.valid) {
      return Response.json({ error: displayNameResult.error }, { status: 400 });
    }
  }

  const project = renameProject(id, name, displayName);

  if (!project) {
    return Response.json({ error: 'Project not found' }, { status: 404 });
  }

  return Response.json(project);
}
