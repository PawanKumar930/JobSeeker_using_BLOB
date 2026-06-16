package com.pw.entity;

import java.io.Serializable;
import java.time.LocalDate;
import jakarta.persistence.Id;
import jakarta.annotation.Nonnull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@SuppressWarnings("serial")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Jobseeker implements Serializable {
	@SequenceGenerator(name = "job_seeker",sequenceName = "job_Seeker_seq",initialValue = 1100,allocationSize = 1)
	@GeneratedValue(generator = "job_seeker",strategy = GenerationType.SEQUENCE)
	@Id
   private Long Id;
	@Nonnull
  private String name;
	@Nonnull
  private LocalDate DoB;
  @Lob
  @Nonnull
  private byte[] photo;
  @Lob
  @Nonnull
  private byte[] resume;
}
