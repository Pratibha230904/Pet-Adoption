package com.petnest.entities;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "Pets")
@ToString(callSuper = true,exclude = {"listedBy","adoptionRequests"})
public class Pet extends BaseEntity{
	private String name;
    private String breed;
    private int age;
    private String gender;
    private String healthInfo;
    private String image;
    @Column(length = 30)
    private String location;
    
    private String cloudinaryPublicId;
    
    @Enumerated(EnumType.STRING)
    private PetStatus status;
    
    @ManyToOne
    @JoinColumn(name = "listed_by")
    private User listedBy;
    
    @OneToMany(mappedBy = "pet",cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AdoptionRequest> adoptionRequests;

	public void addNewRequest(AdoptionRequest request) {
		this.adoptionRequests.add(request);
		request.setPet(this);
		
	}
}
