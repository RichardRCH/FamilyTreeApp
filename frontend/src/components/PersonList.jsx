/**
 * PersonList.jsx
 * Table listing all persons with Add, Edit and Delete actions.
 *
 * Props:
 *   persons    {Array}    – list of Person objects
 *   categories {Array}    – list of Category objects (used for display name)
 *   onAdd      {Function} – triggers adding a new person
 *   onEdit     {Function} – called with a Person object to edit
 *   onDelete   {Function} – called with a person ID to delete
 */

import React from 'react';

export default function PersonList({ persons, categories, onAdd, onEdit, onDelete }) {
  const getCategoryName = (categoryId) => {
    // TODO: find category by id in categories array, return name
    return '';
  };

  return (
    <div>
      {/* TODO: render "Add Person" button calling onAdd() */}
      {/* TODO: render a table with columns:
            Name | Category | Date of Birth | Date of Death | Country | City | Actions */}
      {/* TODO: for each person, render a row with Edit and Delete buttons */}
    </div>
  );
}
