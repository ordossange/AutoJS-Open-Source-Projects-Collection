'use client';

import { useEditorStore } from '@/stores/editorStore';
import { NodeType } from '@/constants';
import EdgeProperties from './EdgeProperties';
import StateNodeProperties from './StateNodeProperties';
import TransitionNodeProperties from './TransitionNodeProperties';
import ProjectSettings from './ProjectSettings';

/**
 * Right sidebar that shows the appropriate property editor for the current selection.
 *
 * @description Routes between EdgeProperties, StateNodeProperties,
 * TransitionNodeProperties, and ProjectSettings based on what the user has
 * selected on the canvas.
 */
export default function PropertyPanel() {
  const {
    selectedNodeId,
    selectedEdgeId,
    nodes,
  } = useEditorStore();

  // An edge is selected
  if (selectedEdgeId) {
    return <div data-testid="property-panel"><EdgeProperties /></div>;
  }

  // A node is selected
  if (selectedNodeId) {
    const node = nodes.find((n) => n.id === selectedNodeId);

    return <div data-testid="property-panel">{
      node?.type === NodeType.Transition ? (
        <TransitionNodeProperties />
      ) : node?.type === NodeType.State ? (
        <StateNodeProperties />
      ) : (
        <ProjectSettings />
      )
    }</div>;
  }

  // Nothing selected — show project settings
  return <div data-testid="property-panel"><ProjectSettings /></div>;
}
