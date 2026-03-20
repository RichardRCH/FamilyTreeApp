/**
 * FamilyTree.jsx
 * Visualises the family tree as a directed graph using React Flow.
 * Each person is a node; parent ? child relationships are edges with arrows.
 * Supports unlimited ancestor depth (grandparents, great-grandparents, etc.).
 */

import React, { useEffect, useState, useCallback } from 'react';
import ReactFlow, {
  MiniMap,
  Controls,
  Background,
  useNodesState,
  useEdgesState,
} from 'reactflow';
import 'reactflow/dist/style.css';
import { personApi } from '../services/api';

/**
 * Converts a flat list of Person objects from the API into
 * ReactFlow nodes and edges.
 *
 * @param {Array} persons - flat array of person objects from the backend
 * @returns {{ nodes: Array, edges: Array }}
 */
function buildGraphElements(persons) {
  // TODO: iterate persons, create one node per person,
  //       create one edge per fatherId/motherId relationship
  return { nodes: [], edges: [] };
}

export default function FamilyTree() {
  const [nodes, setNodes, onNodesChange] = useNodesState([]);
  const [edges, setEdges, onEdgesChange] = useEdgesState([]);
  const [loading, setLoading]            = useState(false);
  const [error, setError]                = useState(null);

  const loadTree = useCallback(async () => {
    // TODO: call personApi.getFullTree(), build graph elements, set nodes/edges
  }, []);

  useEffect(() => {
    loadTree();
  }, [loadTree]);

  if (loading) return <div>Loading tree…</div>;
  if (error)   return <div>Error: {error}</div>;

  return (
    <div style={{ width: '100%', height: '600px' }}>
      {/* TODO: render ReactFlow with nodes, edges, MiniMap, Controls, Background */}
    </div>
  );
}
