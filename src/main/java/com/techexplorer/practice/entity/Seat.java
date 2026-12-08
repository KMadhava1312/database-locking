package com.techexplorer.practice.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
public class Seat {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String movieName;

	private boolean booked;

	@Version
	private int version;

	public Seat() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Seat(Long id, String movieName, boolean booked, int version) {
		super();
		this.id = id;
		this.movieName = movieName;
		this.booked = booked;
		this.version = version;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public boolean isBooked() {
		return booked;
	}

	public void setBooked(boolean booked) {
		this.booked = booked;
	}

	public int getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	}

	@Override
	public int hashCode() {
		return Objects.hash(booked, id, movieName, version);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seat other = (Seat) obj;
		return booked == other.booked && Objects.equals(id, other.id) && Objects.equals(movieName, other.movieName)
				&& version == other.version;
	}

	@Override
	public String toString() {
		return "Seat [id=" + id + ", movieName=" + movieName + ", booked=" + booked + ", version=" + version + "]";
	}

}
