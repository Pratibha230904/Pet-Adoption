import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import { getToken } from "../services/UserServices";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import Container from "react-bootstrap/Container";
import Table from "react-bootstrap/Table";
import Button from "react-bootstrap/Button";

function Applications() {
  const [applications, setApplications] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    const token = getToken();
    if (!token) {
      navigate("/signin");
      return;
    }

    axios
      .get("http://localhost:8080/applications/pet-applications", {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      })
      .then((res) => {
        setApplications(res.data);
      })
      .catch((err) => {
        toast.error("Failed to fetch applications");
        console.error(err);
      });
  }, [navigate]);

  const handleApprove = (petId) => {
    const token = getToken();
    axios
      .put(
        `http://localhost:8080/applications/application-approve/${petId}`,
        {},
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      )
      .then((res) => {
        toast.success(res.data.message || "Application Approved");
        // Optionally update UI without re-fetching
        setApplications((prev) =>
          prev.map((app) =>
            app.requestId === petId ? { ...app, status: "APPROVED" } : app
          )
        );
      })
      .catch((err) => {
        toast.error("Approval failed");
        console.error(err);
      });
  };

  return (
    <Container className="py-4">
      <ToastContainer />
      <h2 className="mb-4">Pet Adoption Applications</h2>
      {applications.length === 0 ? (
        <p className="text-muted">No applications yet.</p>
      ) : (
        <Table striped bordered hover responsive>
          <thead>
            <tr>
              <th>#</th>
              <th>Pet Name</th>
              <th>Requested By</th>
              <th>Email</th>
              <th>Message</th>
              <th>Status</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            {applications.map((app, index) => (
              <tr key={app.requestId}>
                <td>{index + 1}</td>
                <td>{app.petName}</td>
                <td>{app.requestedByName}</td>
                <td>{app.requestedByEmail}</td>
                <td>{app.message}</td>
                <td>{app.status}</td>
                <td>
                  {app.status === "PENDING" ? (
                    <Button
                      variant="success"
                      onClick={() => handleApprove(app.requestId)}
                    >
                      Approve
                    </Button>
                  ) : (
                    <span className="text-success fw-bold">Approved</span>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </Table>
      )}
    </Container>
  );
}

export default Applications
