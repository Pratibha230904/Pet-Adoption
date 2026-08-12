package com.petnest.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "adoption_requests")
public class AdoptionRequest extends BaseEntity {
	 	@ManyToOne
	 	@JoinColumn(name="pet_id")
	    private Pet pet;

	    @ManyToOne
	    @JoinColumn(name = "requested_by")
	    private User requestedBy;

	    @ManyToOne
	    @JoinColumn(name = "approved_by", nullable = true)
	    private User approvedBy;
	    @Column(length = 60)
	    private String message;
	    
	    @Enumerated(EnumType.STRING)
	    private RequestStatus status; // PENDING / APPROVED / REJECTED

}
