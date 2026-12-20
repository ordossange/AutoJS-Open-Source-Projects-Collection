const NodeRSA = require('node-rsa');
var key = new NodeRSA({
	b: 512
});


// key.generateKeyPair();
// console.log(key.exportKey('pkcs8-public'));
// console.log(key.exportKey('pkcs8-private'));

var publicKey =
	`-----BEGIN PUBLIC KEY-----
MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAqwEDC2qq+Dg4nwGA+svd
Nr/Dg4Op1vXeD5H00/4J2KxBplfhc9cexGoisRVcH/GyhjPQtynn79ybWfCo5DxR
SiSIoqeB4//JG5c8zsuTaqaKbcyfQjlRelYABRGyqm8cRApg4ZVx6Or7+1AsIMLK
DzykHGCPxww/P00S9NhuKOEak8KXvjtNPUCq+5OMPHBVlYJgMrrfRlRTf87COdA3
Th743Ov2z5kh+V1wPiWU6htXXLA1biXWY0mveXFZIxrz3T2ji6LuZMg0rv9bOhSF
yQFqrP1THLAG2khcLK78muMMFkFMMHBv1Odms1XXpgOn9eMClMRqMCgwfGQ6mlL5
CwIDAQAB
-----END PUBLIC KEY-----`;


var privateKey =
	`-----BEGIN PRIVATE KEY-----
REDACTED
-----END PRIVATE KEY-----`;


key = new NodeRSA();
key.importKey(publicKey);


//key.importKey(privateKey);
// const text = 'Hello RSA!';
// const encrypted = key.encrypt(text, 'base64');
// console.log('encrypted: ', encrypted);
// const decrypted = key.decrypt(encrypted, 'utf8');
// console.log('decrypted: ', decrypted);


module.exports = {
	privateKey,
	publicKey,
	encode: function(text) {
		return key.encrypt(text, 'base64');
	},
	decode: function(encrypted) {
		return key.decrypt(encrypted, 'utf8');
	}
}
