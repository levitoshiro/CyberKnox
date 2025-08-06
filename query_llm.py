import sys
import requests

# LLM Server URL (running locally)
LLM_API_URL = "http://localhost:8000/completion"

def query_local_llm(prompt):
    """Query the locally running LLM model (DeepSeek-8B)."""
    try:
        payload = {
            "model": "deepseek-8b",
            "prompt": prompt,
            "temperature": 0.5,
            "top_p": 0.9,
            "max_tokens": 250
        }
        response = requests.post(LLM_API_URL, json=payload)
        response_json = response.json()
        
        return response_json.get("choices", [{}])[0].get("text", "No response from AI.")
    
    except Exception as e:
        return f"Error querying AI: {e}"

if __name__ == "__main__":
    prompt = sys.argv[1]
    result = query_local_llm(prompt)
    print(result)
