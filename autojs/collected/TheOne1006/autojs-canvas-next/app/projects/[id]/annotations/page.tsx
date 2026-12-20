'use client';

import { use } from 'react';
import AnnotationPanel from '@/components/annotation/AnnotationPanel';

export default function AnnotationsPage({ params }: { params: Promise<{ id: string }> }) {
  const { id } = use(params);
  return <AnnotationPanel projectId={id} onClose={() => window.history.back()} />;
}
