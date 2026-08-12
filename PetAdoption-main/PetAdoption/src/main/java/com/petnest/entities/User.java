package com.petnest.entities;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name="users")
@ToString(callSuper = true,exclude = {"adoptionRequests","approvedRequests","listedPets"})
public class User extends BaseEntity implements UserDetails{
	
	@Column(length = 20, name = "first_name") 
	private String firstName;
	@Column(length = 30, name = "last_name") 
	private String lastName;
	@Column(length = 30, unique = true)
	@NotNull@Email
    private String email;
	@Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role; // USER or ADMIN
    
    @OneToMany(mappedBy = "requestedBy",cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AdoptionRequest> adoptionRequests;
    
    @OneToMany(mappedBy = "approvedBy")
    private Set<AdoptionRequest> approvedRequests;
    
    @OneToMany(mappedBy = "listedBy",cascade = CascadeType.ALL, orphanRemoval = true) 
    private Set<Pet> listedPets;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return List.of(new SimpleGrantedAuthority(this.role.name()));
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return this.email;
	}

	public void addPet(Pet pet) {
		this.listedPets.add(pet);
		pet.setListedBy(this);
		
	}
	
	public void removePet(Pet pet) {
		this.listedPets.remove(pet);
		pet.setListedBy(null);
		
	}

	public void addAdoptionRequest(AdoptionRequest request) {
		this.adoptionRequests.add(request);
		request.setRequestedBy(this);
		
	}
	
	
}
