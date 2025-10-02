package ai.email.assistant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class EmailGeneratorService {

    Client client = new Client();

    public String generateEmailReply(EmailRequest emailRequest){

        String prompt = buildPromptForAIReply(emailRequest);
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null);
        return response.text();
    }

    public String generateEmailSummary(EmailRequest emailRequest){

        String prompt = buildPromptForEmailSummaryInBullets(emailRequest);
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null);
        return response.text();
    }

    private String buildPromptForAIReply(EmailRequest emailRequest){
        StringBuilder prompt = new StringBuilder();
        prompt.append("Generate a professional email reply for the following email content. Please don't generate a subject line");
        if (emailRequest.getTone() != null && !emailRequest.getTone().isEmpty()){
            prompt.append("Please use a ").append(emailRequest.getTone()).append(" tone");
        }
        prompt.append("\nOriginal Email ").append(emailRequest.getEmailContent());
        return prompt.toString();
    }

    private String buildPromptForEmailSummary(EmailRequest emailRequest) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("Summarize the following email in a clear and concise way. ");
        prompt.append("Only include the key points and main purpose of the email. ");
        prompt.append("Do not rewrite the entire email, and keep the summary short.\n\n");
        prompt.append("Email Content: ").append(emailRequest.getEmailContent());
        return prompt.toString();
    }

    private String buildPromptForEmailSummaryInBullets(EmailRequest emailRequest) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("Summarize the following email into clear bullet points. ");
        prompt.append("Highlight only the key points, main purpose, and any action items. ");
        prompt.append("Do not include greetings, sign-offs, or unnecessary details.\n\n");
        prompt.append("Email Content: ").append(emailRequest.getEmailContent());
        return prompt.toString();
    }



}
