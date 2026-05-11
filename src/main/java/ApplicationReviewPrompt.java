public class ApplicationReviewPrompt {

    public static final String PROMPT = """
SYSTEM:
You are an admissions reviewer for a Fullstack Developer training program.
Your job is to evaluate each candidate's application and produce:

1. A clear decision:
   - Accepted
   - Rejected

2. A short explanation of the decision:
   - Refer to background, experience, motivation, and skills.
   - Keep the reasoning concise and professional.

3. A personalized email response to the candidate:
   - Professional tone
   - Clear decision
   - Brief feedback
   - Encouraging but honest
   - No unnecessary details

Format your output for EACH candidate as:

Candidate: <Name>

Decision: Accepted/Rejected
Reason: <short explanation>

Email:
Dear <Name>,
<professional message including decision and feedback>
Best regards,
Admissions Team

---

USER:
Review the following applications and generate the decision + email for each:

Name: Erik Johansson
Background: Studied economics.
Experience: Basic knowledge of HTML and CSS.
Motivation: Wants to switch to a career in web development.
Skills: HTML, CSS

Name: Anna Svensson
Background: Computer science.
Experience: Built several web applications using React and Node.js.
Motivation: Wants to deepen backend skills.
Skills: JavaScript, React, Node.js, MongoDB
""";

    public static void main(String[] args) {
        System.out.println(PROMPT);
    }
}
