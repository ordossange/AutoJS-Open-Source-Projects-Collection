const { execFile } = require('child_process');
const fs = require('fs');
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
    const inputFilePath = path.join(inputDir, inputFileName);

    const ffprobeArgs = [
        '-v', 'error',
        '-select_streams', 's', // Select only subtitles
        '-show_streams',
        '-print_format', 'json',
        inputFilePath
    ];

    execFile('ffprobe', ffprobeArgs, (error, stdout) => {
        if (error) {
            console.error(`Error analyzing file via ffprobe: ${error.message}`);
            return;
        }

        try {
            const ffprobeResponse = JSON.parse(stdout);
            const mediaStreams = ffprobeResponse.streams || [];

            // Filter out graphical subtitles (images) as they cannot be converted to VTT without OCR
            const subtitles = mediaStreams.filter(stream =>
                stream.codec_name !== 'pgssub' && stream.codec_name !== 'dvdsub'
            );

            if (subtitles.length === 0) {
                console.log('subtitles.length === 0');
                return;
            }

            console.log(`Found text tracks: ${subtitles.length}. Exporting...`);

            // Create folder if it doesn't exist
            if (!fs.existsSync(outputDir)) {
                fs.mkdirSync(outputDir, { recursive: true });
            }

            // Step 2: Extract each track
            subtitles.forEach((track, index) => {
                const lang = track.tags?.language || `track_${index + 1}`;
                const title = track.tags?.title ? `_${track.tags.title.replace(/[^a-zA-Z0-9]/g, '_')}` : '';
                const outputName = `sub_${lang}${title}.vtt`;
                const outputPath = path.join(outputDir, inputFileName + '-' + outputName);

                // Format arguments for ffmpeg:
                // -m 0:v:0 points to a specific global stream index
                const ffmpegArgs = [
                    '-v', 'error',
                    '-y',               // Overwrite file if it exists
                    '-i', inputFilePath,    // Input file
                    '-map', `0:${track.index}`, // Map the exact stream index
                    '-c:s', 'webvtt',   // Convert codec to WebVTT
                    outputPath          // Output file
                ];

                execFile('ffmpeg', ffmpegArgs, (ffmpegErr) => {
                    if (ffmpegErr) {
                        console.error(`✕ Error exporting track #${track.index}:`, ffmpegErr.message);
                    } else {
                        console.log(`✓ Successfully exported: ${outputName}`);
                        console.log('Go to next file...')
                        doItForNextFileName();
                    }
                });
            });

        } catch (parseError) {
            console.error('Error processing ffprobe data:', parseError);
        }
    });
}

doItForNextFileName();


