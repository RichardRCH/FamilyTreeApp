/**
 * App.jsx
 * Root component. Manages top-level state and navigation between
 * the three main views:
 *   • "tree"       – FamilyTree visual graph
 *   • "persons"    – PersonList + PersonForm
 *   • "categories" – CategoryManager
 */

import React, { useState, useEffect } from 'react';
import FamilyTree       from './components/FamilyTree';
import PersonList       from './components/PersonList';
import PersonForm       from './components/PersonForm';
import CategoryManager  from './components/CategoryManager';
import { personApi, categoryApi } from './services/api';

export default function App() {
  const [view,       setView]       = useState('tree');  // 'tree' | 'persons' | 'categories'
  const [persons,    setPersons]    = useState([]);
  const [categories, setCategories] = useState([]);
  const [editPerson, setEditPerson] = useState(null);    // null = create mode
  const [showForm,   setShowForm]   = useState(false);

  useEffect(() => {
    // TODO: on mount, load all persons and categories from API
  }, []);

  const handleAddPerson = () => {
    // TODO: set editPerson to null, show form
  };

  const handleEditPerson = (person) => {
    // TODO: set editPerson to person, show form
  };

  const handleDeletePerson = async (id) => {
    // TODO: call personApi.remove(id), reload persons list
  };

  const handleSavePerson = async (formData) => {
    // TODO: if editPerson exists call personApi.update, else personApi.create
    //       then hide form and reload persons list
  };

  const handleCancelForm = () => {
    // TODO: hide form, clear editPerson
  };

  return (
    <div>
      {/* TODO: render a navigation bar with three links:
            "Family Tree" | "People" | "Categories" */}

      {/* TODO: render the active view:
            view === 'tree'       ? <FamilyTree />
            view === 'persons'    ? <PersonList …/> and conditionally <PersonForm …/>
            view === 'categories' ? <CategoryManager /> */}
    </div>
  );
}
