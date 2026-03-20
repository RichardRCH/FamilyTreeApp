/**
 * CategoryManager.jsx
 * Allows the user to view, add, edit and delete categories.
 * Categories are fully dynamic — no hard-coded list.
 *
 * Props: none (manages its own state via API calls)
 */

import React, { useState, useEffect } from 'react';
import { categoryApi } from '../services/api';

export default function CategoryManager() {
  const [categories, setCategories] = useState([]);
  const [editingId,  setEditingId]  = useState(null);  // ID of the category being edited
  const [formData,   setFormData]   = useState({ name: '', description: '' });
  const [loading,    setLoading]    = useState(false);
  const [error,      setError]      = useState(null);

  useEffect(() => {
    // TODO: load categories on mount via categoryApi.getAll()
  }, []);

  const handleAdd = () => {
    // TODO: reset form, set editingId to 'new'
  };

  const handleEdit = (category) => {
    // TODO: populate formData with category values, set editingId
  };

  const handleDelete = async (id) => {
    // TODO: call categoryApi.remove(id), reload list
  };

  const handleSave = async (e) => {
    e.preventDefault();
    // TODO: if editingId === 'new' call categoryApi.create(formData),
    //       otherwise call categoryApi.update(editingId, formData), then reload
  };

  const handleCancel = () => {
    // TODO: reset editingId and formData
  };

  if (loading) return <div>Loading categories…</div>;
  if (error)   return <div>Error: {error}</div>;

  return (
    <div>
      {/* TODO: render category list with Edit and Delete buttons per row */}
      {/* TODO: render Add Category button */}
      {/* TODO: conditionally render inline form when editingId is set */}
    </div>
  );
}
