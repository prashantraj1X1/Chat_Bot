import google.generativeai as genai


def generate_summary(image_path,user1,user2):
  genai.configure(api_key="AIzaSyA-1LrrRjkYlysEnts4fOionUW5lOSXQ4w")
  myfile = genai.upload_file(image_path)

  model = genai.GenerativeModel("gemini-1.5-flash")
  result = model.generate_content(
      [myfile, f"Combine the detected text into a clear, meaningful, and human-readable summary in which message is being conveyed to {user2}. Feel free to use emojis to enhance readability. Just provide the final output without any additional explanation. you can change lines of text and format it as you like . Make it informal chat ."],
  )

  return {user1 :result.text}
image_path = "./saved_labels.txt"
try:
  summary_json = generate_summary(image_path,"BOT 1","BOT 2")
  print(summary_json)
except Exception as e:
  print(f"An error occurred: {e}")