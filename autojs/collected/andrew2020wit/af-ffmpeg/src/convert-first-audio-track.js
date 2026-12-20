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

const inputFilePath = path.join(outputDir, 'audio-track-fix-' + inputFileName)

const outputPath = path.join(outputDir, 'audio-track-converted-' + inputFileName);

// ffmpeg -i input.mp4 -c:v copy -c:a aac output.mp4

const ffmpegArgs = [
    '-i', inputFilePath,
    '-c:v', 'copy',
    '-c:a', 'aac',
    outputPath
];

execFile('ffmpeg', ffmpegArgs, (err) => {
    if (err) {
        console.error(`✕ Error changing audio track:`, err.message);
    } else {
        console.log(`\n✓ Done! New file saved as: ${outputPath}`);
    }
});
