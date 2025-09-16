package vn.iotstar.baitapwebcurd.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="videos")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private String videopath;

    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;

	public void setVideopath(String fileName) {
		// TODO Auto-generated method stub
		
	}

	public int getId() {
		// TODO Auto-generated method stub
		return 0;
	}

	public void setCategory(Category category2) {
		// TODO Auto-generated method stub
		
	}

	public String getVideopath() {
		// TODO Auto-generated method stub
		return null;
	}
}
