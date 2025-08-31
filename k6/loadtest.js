import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  duration: '30s',
  vus: 10,
  thresholds: {
    http_req_failed: ['rate==0'],
    http_req_duration: ['p(95)<60000'], // tolerant
    checks: ['rate==1'],
  },
};

const BASE_URL = __ENV.BASE_URL || 'http://localhost:8080';

export default function () {
  const res = http.get(`${BASE_URL}/api/incidents`);
  check(res, {
    'status ist 200': (r) => r.status === 200,
    'enthält incidents': (r) => r.body.includes('number'),
  });
  sleep(1);
}