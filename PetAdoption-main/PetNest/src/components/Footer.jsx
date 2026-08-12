import React from "react";
import { Container, Row, Col } from "react-bootstrap";
import { Link } from "react-router-dom";

function Footer() {
  return (
    <footer className="bg-light text-dark pt-4 border-top mt-auto">
      <Container>
        <Row className="mb-3">
          <Col md={4} className="mb-3">
            <h5 className="text-primary fw-bold">PetNest</h5>
            <p className="text-muted">
              Connecting paws with homes. Adopt love, share joy.
            </p>
          </Col>

          <Col md={4} className="mb-3">
            <h6 className="fw-semibold">Quick Links</h6>
            <ul className="list-unstyled">
              <li><Link to="/" className="text-decoration-none text-dark">Home</Link></li>
              <li><Link to="/about" className="text-decoration-none text-dark">About Us</Link></li>
              <li><Link to="/contact" className="text-decoration-none text-dark">Contact</Link></li>
              <li><Link to="/my-pets" className="text-decoration-none text-dark">My Pets</Link></li>
            </ul>
          </Col>

          <Col md={4} className="mb-3">
            <h6 className="fw-semibold">Contact Us</h6>
            <p className="mb-1 text-muted">Email: support@petnest.com</p>
            <p className="mb-1 text-muted">Phone: +91 8766491081</p>
            <p className="text-muted">Location: Mumbai, India</p>
          </Col>
        </Row>

        <Row className="pt-3 border-top">
          <Col className="text-center text-muted small">
            © {new Date().getFullYear()} PetNest. All rights reserved.
          </Col>
        </Row>
      </Container>
    </footer>
  );
};

export default Footer;
