package {{package}}.samples.binder;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.validator.EmailValidator;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.textfield.TextFieldValidation;

@Sample(title = "Validation", description = """
		`Binder` connects fields to a bean and validates them with your rules: required \
		fields, a format, a range. Save writes the bean only when every field is valid.""",
		related = TextFieldValidation.class)
public class BinderValidation extends Composite<Div> {

	private final EventLog events = new EventLog();

	public static class Signup {

		private String name = "";

		private String email = "";

		private Integer age;

		public String getName() {
			return this.name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return this.email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public Integer getAge() {
			return this.age;
		}

		public void setAge(Integer age) {
			this.age = age;
		}

	}

	public BinderValidation() {
		VerticalLayout layout = new VerticalLayout();
		TextField name = new TextField("Name");
		EmailField email = new EmailField("Email");
		IntegerField age = new IntegerField("Age");

		Binder<Signup> binder = new Binder<>();
		binder.forField(name).asRequired("Enter your name").bind(Signup::getName, Signup::setName);
		binder.forField(email)
			.asRequired("Enter your email")
			.withValidator(new EmailValidator("That isn't an email address"))
			.bind(Signup::getEmail, Signup::setEmail);
		binder.forField(age)
			.withValidator((value) -> value == null || value >= 18, "You must be 18 or older")
			.bind(Signup::getAge, Signup::setAge);

		Signup signup = new Signup();
		Button save = new Button("Sign up", (event) -> {
			if (binder.writeBeanIfValid(signup)) {
				this.events.add("Welcome, " + signup.getName());
			}
		});
		save.addThemeVariants(ButtonVariant.PRIMARY);

		layout.setPadding(false);
		layout.add(new FormLayout(name, email, age), save);

		getContent().add(layout, this.events);
	}

}
