package com.scm.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Contact {
   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cid;
	private String name;
	private String email;
	private String address;
	private String picture;
	
	@Column(length = 1000)
	private String description;
	
	@Builder.Default
	private boolean favorite=false;
	private String phoneNumber;
	private String linkedInLink;
	private String websiteLink;
	private String cloudinaryImagePublicId;
//	private List<String> socialLink=new ArrayList<>();
	@ManyToOne
	@JsonIgnore
	private User user;
    
	@OneToMany(mappedBy = "contact",orphanRemoval = true ,cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<SocialLink> socialLinks=new ArrayList<SocialLink>();
}
