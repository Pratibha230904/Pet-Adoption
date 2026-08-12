import React from "react";
import { Container, Row, Col, Image, Card } from "react-bootstrap";
import aboutImg from "../assets/PetAdoption.jpg";

function AboutUs() {
  return (
    <div style={{ backgroundColor: "#fdfdfd", minHeight: "100vh", paddingTop: "80px" }}>
      <Container className="py-5">
        <Row className="align-items-center">
          <Col md={6} className="mb-4 mb-md-0">
            <Image
              src={aboutImg}
              alt="About PetNest"
              fluid
              rounded
              className="shadow-sm"
            />
          </Col>

          <Col md={6}>
            <h2 className="fw-bold mb-3 text-primary">About PetNest</h2>
            <p className="lead text-secondary">
              At <strong>PetNest</strong>, we believe every pet deserves a loving home.
              Our platform connects pet lovers with pets in need of care,
              offering a secure and heartwarming adoption experience.
            </p>

            <p className="text-muted">
              Whether you're looking to adopt, foster, or help others find their furry companions,
              PetNest is your trusted place. Our mission is to simplify pet adoption while promoting
              kindness and compassion in our community.
            </p>

            <Card className="mt-4 border-0 shadow-sm bg-light">
              <Card.Body>
                <h5 className="text-primary fw-semibold">Our Vision</h5>
                <p className="mb-0 text-muted">
                  A world where every pet has a home, and every human has a loyal companion.
                </p>
              </Card.Body>
            </Card>
          </Col>
        </Row>
      </Container>
    </div>
  )
}

export default AboutUs
