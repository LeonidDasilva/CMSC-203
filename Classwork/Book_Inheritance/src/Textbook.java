
public class Textbook extends Book {

	private String topic;

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public String getTopic() {
		return topic;
	}

	@Override
	public String toString() {
		return "Textbook Topic: " + topic;
	}
}