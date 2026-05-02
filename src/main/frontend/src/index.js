import React from 'react';
import ReactDOM from 'react-dom/client';
import './index.css';
import reportWebVitals from './reportWebVitals';
import Routings from './Routing/Routing';
import { Provider } from 'react-redux';
import store from './Redux/Store/Store';
import { Toaster } from 'sonner';  // ✅ import Toaster
import FindFaculty from './Components/faculty/findFaculty';
import AddSubject from './Components/Subject/addsubject';
import AdminDashBoard from './Components/Admin/dashboard';
import Contact from './Components/commom/contact';
const root = ReactDOM.createRoot(document.getElementById('root'));

root.render(
  <React.StrictMode>
    <Provider store={store}>
      <Routings />
      <Toaster richColors position="top-center" />  {/* ✅ toast container */}
    </Provider>
  </React.StrictMode>
);

reportWebVitals();
