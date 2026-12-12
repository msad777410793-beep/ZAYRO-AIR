import {test} from 'node:test';
import assert from 'node:assert/strict';
import {derive,seal,open} from '../public/crypto.mjs';
const secret='0123456789abcdef0123456789abcdef';
test('paired devices decrypt binary chunks',async()=>{const a=await derive(secret),b=await derive(secret);assert.equal(a.room,b.room);const bytes=crypto.getRandomValues(new Uint8Array(65536));const p=await seal(a.key,bytes,'transfer:0');assert.deepEqual(await open(b.key,p,'transfer:0'),bytes);});
test('wrong key and wrong context rejected',async()=>{const a=await derive(secret),b=await derive('f'.repeat(32));const p=await seal(a.key,new Uint8Array([1,2]),'transfer:0');await assert.rejects(open(b.key,p,'transfer:0'));await assert.rejects(open(a.key,p,'transfer:1'));});
test('empty payload and unique nonce',async()=>{const a=await derive(secret);const p=await seal(a.key,new Uint8Array(),'x'),q=await seal(a.key,new Uint8Array(),'x');assert.notEqual(p.iv,q.iv);assert.equal((await open(a.key,p,'x')).length,0);});