CREATE TABLE IF NOT EXISTS service_item (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(40) NOT NULL UNIQUE,
  name VARCHAR(120) NOT NULL,
  department VARCHAR(120) NOT NULL,
  description VARCHAR(1000),
  required_materials TEXT,
  processing_days INT NOT NULL DEFAULT 5,
  enabled BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS application_case (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  case_no VARCHAR(40) NOT NULL UNIQUE,
  service_item_id BIGINT NOT NULL,
  applicant_name VARCHAR(80) NOT NULL,
  applicant_phone VARCHAR(30) NOT NULL,
  application_note VARCHAR(1000),
  status VARCHAR(24) NOT NULL DEFAULT 'DRAFT',
  review_comment VARCHAR(1000),
  submitted_at TIMESTAMP NULL,
  reviewed_at TIMESTAMP NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_case_service FOREIGN KEY (service_item_id) REFERENCES service_item(id),
  INDEX idx_case_status_created (status, created_at),
  INDEX idx_case_applicant_phone (applicant_phone)
);
CREATE TABLE IF NOT EXISTS case_event (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  case_id BIGINT NOT NULL,
  from_status VARCHAR(24) NOT NULL,
  to_status VARCHAR(24) NOT NULL,
  actor VARCHAR(80) NOT NULL,
  comment VARCHAR(1000),
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_case_event_case FOREIGN KEY (case_id) REFERENCES application_case(id),
  INDEX idx_case_event_case_created (case_id, created_at)
);
