/**
 * PersonForm.jsx
 * Form to create or edit a Person.
 * Fields: firstName, lastName, category (dropdown), dateOfBirth,
 *         dateOfDeath (optional), country, city,
 *         father (dropdown from existing persons, optional),
 *         mother (dropdown from existing persons, optional).
 *
 * Props:
 *   person    {Object|null}  – populated when editing; null when creating
 *   categories {Array}       – list of Category objects for the dropdown
 *   persons   {Array}        – list of all Person objects for parent dropdowns
 *   onSave    {Function}     – called with the saved person data
 *   onCancel  {Function}     – called when the user cancels
 */

import React, { useState, useEffect } from 'react';

const EMPTY_FORM = {
  firstName:   '',
  lastName:    '',
  categoryId:  '',
  dateOfBirth: '',
  dateOfDeath: '',
  country:     '',
  city:        '',
  fatherId:    '',
  motherId:    '',
};

export default function PersonForm({ person, categories, persons, onSave, onCancel }) {
  const [formData, setFormData] = useState(EMPTY_FORM);

  useEffect(() => {
    // TODO: if person prop is provided, populate formData with existing values
  }, [person]);

  const handleChange = (e) => {
    // TODO: update formData field on input change
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    // TODO: validate required fields, then call onSave(formData)
  };

  return (
    <form onSubmit={handleSubmit}>
      {/* TODO: render input fields for each formData property */}
      {/* TODO: render category dropdown */}
      {/* TODO: render father/mother dropdowns filtered to avoid circular references */}
      {/* TODO: render Save and Cancel buttons */}
    </form>
  );
}
