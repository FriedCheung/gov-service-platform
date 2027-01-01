-- Apply once to an existing GovService database.
-- review_comment and reviewed_at already exist in the initial application_case schema.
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
