const { execFile } = require('child_process');
const readline = require('readline');
const path = require('path');
const { readdirSync} = require('fs');

const inputDir = './input';
const outputDir = './output';


const inputFiles = readdirSync(inputDir).filter(file => file !== '.gitkeep');

if (!inputFiles?.length) {
    console.error('No available files in the input folder.');
    process.exit(1);
}

const inputFileName = inputFiles[0];

const inputFilePath = path.join(inputDir, inputFileName)

const outputPath = path.join(outputDir, 'audio-track-fix-' + inputFileName);

// Step 1: Get the list of audio tracks via ffprobe
const ffprobeArgs = [
    '-v', 'error',
    '-select_streams', 'a', // Select only audio
    '-show_streams',
    '-print_format', 'json',
    inputFilePath
];

execFile('ffprobe', ffprobeArgs, (error, stdout) => {
    if (error) {
        console.error(`Error analyzing file: ${error.message}`);
        return;
    }

    try {
        const data = JSON.parse(stdout);
        const audioTracks = data.streams || [];

        if (audioTracks.length === 0) {
            console.log('No audio tracks found in this video file.');
            return;
        }

        console.log('\nAvailable audio tracks:');
        audioTracks.forEach((track, index) => {
            const lang = track.tags?.language || 'unknown';
            const title = track.tags?.title ? ` (${track.tags.title})` : '';
            const codec = track.codec_name;
            const channels = track.channels ? `${track.channels}ch` : '';
            const isDefault = track.disposition?.default === 1 ? '[Current Default]' : '';

            console.log(`${index + 1}. Language: ${lang}${title} | Codec: ${codec} ${channels} ${isDefault}`);
        });

        // Step 2: Ask the user to select a track
        askUserForTrack(audioTracks);

    } catch (e) {
        console.error('Error processing ffprobe data:', e);
    }
});

function askUserForTrack(audioTracks) {
    const rl = readline.createInterface({
        input: process.stdin,
        output: process.stdout
    });

    rl.question('\nEnter the track number you want to make default: ', (answer) => {
        const selectedIndex = parseInt(answer, 10) - 1;

        if (isNaN(selectedIndex) || selectedIndex < 0 || selectedIndex >= audioTracks.length) {
            console.log('Invalid selection. Please try again.');
            rl.close();
            askUserForTrack(audioTracks); // Recursively ask again
            return;
        }

        rl.close();
        const chosenTrack = audioTracks[selectedIndex];
        // Audio stream index relative to ONLY audio tracks (e.g., 0, 1, 2)
        const audioStreamIndex = selectedIndex;

        console.log(`\nTrack #${answer} selected. Starting processing...`);
        makeAudioDefault(audioStreamIndex);
    });
}

// Step 3: Change disposition flags via ffmpeg, removing all non-default audio tracks
function makeAudioDefault(targetAudioIndex) {
    const ffmpegArgs = [
        '-v', 'error',
        '-y',
        '-i', inputFilePath,
        '-map', '0:v',             // Copy all video streams
        '-map', `0:a:${targetAudioIndex}`, // Copy only the selected audio track
        '-map', '0:s?',            // Copy subtitles if present
        '-map', '0:d?',            // Copy data streams if present
        '-c', 'copy',              // No transcoding, just copying streams (very fast)

        // Set the default flag for the selected (now only) audio track
        '-disposition:a:0', 'default',

        outputPath
    ];

    execFile('ffmpeg', ffmpegArgs, (err) => {
        if (err) {
            console.error(`✕ Error changing audio track:`, err.message);
        } else {
            console.log(`\n✓ Done! New file saved as: ${outputPath}`);
            console.log('The selected audio track will now start first in all players.');
        }
    });
}

