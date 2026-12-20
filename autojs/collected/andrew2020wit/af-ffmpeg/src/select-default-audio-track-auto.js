const { execFile } = require('child_process');
const path = require('path');
const { readdirSync} = require('fs');

const inputDir = './input';
const outputDir = './output';


const inputFiles = readdirSync(inputDir).filter(file => file !== '.gitkeep');

if (!inputFiles?.length) {
    console.error('No available files in the input folder.');
    process.exit(1);
}

function doItForNextFileName() {
    if (!inputFiles.length) {
        console.log('No files to do.');
        return;
    }

    const inputFileName = inputFiles.pop();

    const inputFilePath = path.join(inputDir, inputFileName)

    const outputPath = path.join(outputDir, 'audio-track-fix-' + inputFileName);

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

            const engTrackIndex = audioTracks.findIndex(track => track.tags?.language?.includes('en'));


            if (engTrackIndex === -1) {
                console.log('No en audio tracks found in this video file.');
                return;
            }

            makeAudioDefault(engTrackIndex);

        } catch (e) {
            console.error('Error processing ffprobe data:', e);
        }
    });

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
                console.log(`\n✓ File Done! New file saved as: ${outputPath}`);
                console.log('The selected audio track will now start first in all players.');

                console.log('Go to next file...')
                doItForNextFileName();
            }
        });
    }
}

doItForNextFileName();





