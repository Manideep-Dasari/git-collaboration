package bhub.Task9.Task_9.model;

public class Task9Model {

	private Long id;
	private String title;
	private String description;

	public Task9Model() {
	}

	public Task9Model(Long id, String title, String description) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "Task7Model [id=" + id + ", title=" + title + ", description=" + description + "]";
	}

}
