from google.oauth2 import service_account
from google.cloud import speech
import io
import os
import sys

def detect_audio_format(audio_file_path):
    """
    Detect audio format and sample rate from file extension and metadata.
    Returns a tuple of (encoding, sample_rate_hertz)
    """
    file_ext = os.path.splitext(audio_file_path)[1].lower()
    
    # Default values
    encoding = speech.RecognitionConfig.AudioEncoding.LINEAR16
    sample_rate = 16000
    
    if file_ext == '.ogg':
        encoding = speech.RecognitionConfig.AudioEncoding.OGG_OPUS
        sample_rate = 48000
    elif file_ext == '.wav':
        encoding = speech.RecognitionConfig.AudioEncoding.LINEAR16
        sample_rate = 16000
    elif file_ext == '.mp3':
        encoding = speech.RecognitionConfig.AudioEncoding.MP3
        sample_rate = 16000
    elif file_ext == '.flac':
        encoding = speech.RecognitionConfig.AudioEncoding.FLAC
        sample_rate = 16000
    elif file_ext == '.m4a':
        encoding = speech.RecognitionConfig.AudioEncoding.MP3
        sample_rate = 16000
    
    return encoding, sample_rate

def speech_to_text(audio_file_path, service_account_path="sa_speech_to_text.json"):
    """
    Convert speech audio to text using Google Cloud Speech-to-Text.
    
    Args:
        audio_file_path (str): Path to the audio file
        service_account_path (str): Path to the service account JSON file
    
    Returns:
        str: Transcribed text or error message
    """
    try:
        # Check if files exist
        if not os.path.exists(service_account_path):
            return f"Error: Service account file '{service_account_path}' not found"
        
        if not os.path.exists(audio_file_path):
            return f"Error: Audio file '{audio_file_path}' not found"
        
        # Initialize Google Cloud Speech client
        credentials = service_account.Credentials.from_service_account_file(service_account_path)
        project_id="speect-text-demo"
        # client = speech.SpeechClient(project=project_id)
        client = speech.SpeechClient(credentials=credentials)
        
        # Read audio file
        with io.open(audio_file_path, "rb") as f:
            content = f.read()
        
        # Create recognition audio object
        audio = speech.RecognitionAudio(content=content)
        
        # Detect audio format and sample rate
        encoding, sample_rate = detect_audio_format(audio_file_path)
        
        print(f"Detected format: {encoding}")
        print(f"Using sample rate: {sample_rate} Hz")
        
        # Configure recognition settings with detected format
        config = speech.RecognitionConfig(
            encoding=encoding,
            sample_rate_hertz=sample_rate,
            language_code="en-US",
            enable_automatic_punctuation=True,
            enable_word_time_offsets=False,
            enable_word_confidence=True,
            model="latest_long"  # Use the latest long-form model for better accuracy
        )
        
        print("Sending request to Google Cloud Speech-to-Text...")
        
        # Perform speech recognition
        response = client.re         
        
        print(f"Response received: {response}")
        print(f"Number of results: {len(response.results)}")
        
        # Process results
        if not response.results:
            # Try with different encoding if OGG_OPUS fails
            if encoding == speech.RecognitionConfig.AudioEncoding.OGG_OPUS:
                print("OGG_OPUS failed, trying with LINEAR16 encoding...")
                config.encoding = speech.RecognitionConfig.AudioEncoding.LINEAR16
                config.sample_rate_hertz = 16000
                
                response = client.streaming_recognize
                print(f"Retry response: {response}")
                print(f"Retry results: {len(response.results)}")
                
                if not response.results:
                    return "No speech detected in the audio file after trying multiple encodings."
            else:
                return "No speech detected in the audio file."
        
        # Extract transcript from the first result
        transcript = response.results[0].alternatives[0].transcript
        confidence = response.results[0].alternatives[0].confidence
        
        print(f"Confidence: {confidence:.2f}")
        return transcript
        
    except FileNotFoundError as e:
        return f"File not found error: {e}"
    except PermissionError as e:
        return f"Permission error: {e}"
    except Exception as e:
        return f"An error occurred: {e}"

def main():
    """Main function to run speech-to-text conversion."""
    # Default file paths
    audio_file = "Rev.mp3"
    service_account_file = "sa_speech_to_text.json"
    
    # Allow command line arguments to override defaults
    if len(sys.argv) > 1:
        audio_file = sys.argv[1]
    if len(sys.argv) > 2:
        service_account_file = sys.argv[2]
    
    print(f"Processing audio file: {audio_file}")
    print(f"Using service account: {service_account_file}")
    
    # Convert speech to text
    result = speech_to_text(audio_file, service_account_file)
    print(f"\nResult: {result}")

if __name__ == "__main__":
    main()