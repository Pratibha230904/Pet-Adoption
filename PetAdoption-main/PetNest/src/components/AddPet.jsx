import { Formik, Form, Field, ErrorMessage } from "formik";
import * as Yup from "yup";
import { getToken } from "../services/UserServices";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import Container from "react-bootstrap/Container";
import Button from "react-bootstrap/Button";

function AddPet() {
  const navigate = useNavigate();

  const initialValues = {
    name: "",
    breed: "",
    age: "",  
    gender: "",
    healthInfo: "",
    location: "",
    image: null,
  };

  const validationSchema = Yup.object({
    name: Yup.string().required("Name is required"),
    breed: Yup.string().required("Breed is required"),
    age: Yup.number()
      .min(0, "Age must be non-negative")
      .max(50, "Age must be realistic (≤ 50)")
      .required("Age is required"),
    gender: Yup.string()
      .matches(/^(Male|Female|Other)$/, "Gender must be 'Male', 'Female', or 'Other'")
      .required("Gender is required"),
    healthInfo: Yup.string().required("Health info is required"),
    location: Yup.string().required("Location is required"),
    image: Yup.mixed().required("Image is required"),
  });

  const handleSubmit = async (values, { setSubmitting, resetForm }) => {
    const token = getToken();
    if (!token) {
      toast.error("You must be signed in to add a pet.");
      return;
    }

    const formData = new FormData();
    for (const key in values) {
      formData.append(key, values[key]);
    }

    try {
      const response = await axios.post("http://localhost:8080/pets/addPet", formData, {
        headers: {
          Authorization: `Bearer ${token}`,
          "Content-Type": "multipart/form-data",
        },
      });

      if (response.status === 201) {
        toast.success("Pet added successfully!");
        resetForm();
        navigate("/my-pets");
      }
    } catch (error) {
      toast.error(error.response?.data?.message || "Failed to add pet");
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <Container className="py-4" style={{marginTop: "6rem"}}>
      <ToastContainer />
      <h2 className="mb-4">Add a New Pet</h2>

      <Formik
        initialValues={initialValues}
        validationSchema={validationSchema}
        onSubmit={handleSubmit}
      >
        {({ isSubmitting, setFieldValue }) => (
          <Form encType="multipart/form-data">
            <div className="mb-3">
              <label>Name</label>
              <Field name="name" className="form-control" />
              <ErrorMessage name="name" component="div" className="text-danger" />
            </div>

            <div className="mb-3">
              <label>Breed</label>
              <Field name="breed" className="form-control" />
              <ErrorMessage name="breed" component="div" className="text-danger" />
            </div>

            <div className="mb-3">
              <label>Age</label>
              <Field name="age" type="number" className="form-control" />
              <ErrorMessage name="age" component="div" className="text-danger" />
            </div>

            <div className="mb-3">
              <label>Gender</label>
              <Field as="select" name="gender" className="form-control">
                <option value="">Select</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
              </Field>
              <ErrorMessage name="gender" component="div" className="text-danger" />
            </div>

            <div className="mb-3">
              <label>Health Info</label>
              <Field name="healthInfo" className="form-control" />
              <ErrorMessage name="healthInfo" component="div" className="text-danger" />
            </div>

            <div className="mb-3">
              <label>Location</label>
              <Field name="location" className="form-control" />
              <ErrorMessage name="location" component="div" className="text-danger" />
            </div>

            <div className="mb-3">
              <label>Image</label>
              <input
                name="image"
                type="file"
                className="form-control"
                onChange={(event) => setFieldValue("image", event.currentTarget.files[0])}
              />
              <ErrorMessage name="image" component="div" className="text-danger" />
            </div>

            <Button type="submit" variant="primary" disabled={isSubmitting}>
              {isSubmitting ? "Submitting..." : "Add Pet"}
            </Button>
          </Form>
        )}
      </Formik>
    </Container>
  );
}

export default AddPet
