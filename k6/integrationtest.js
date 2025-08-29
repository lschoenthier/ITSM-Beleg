import http from 'k6/http';
import { check } from 'k6';

export const options = {
  vus: 1,
  iterations: 2,
};

export default function () {

  const BASE_URL = __ENV.BASE_URL || 'http://localhost:8080';

  // Test 1: Liste aller Incidents
  let res = http.get(`${BASE_URL}/api/incidents`);
  check(res, {
    'GET /api/incidents status 200': (r) => r.status === 200,
    'GET /api/incidents enthält Feld': (r) => r.body.includes('short_description'),
  });

  // Test 2: Ein einzelner Incident
  let res2 = http.get(`${BASE_URL}/api/incident/INC0000060`);
  check(res2, {
    'GET /api/incident/:id status 200': (r) => r.status === 200,
    'GET /api/incident/:id enthält ID': (r) => r.body.includes('INC0000060'),
  });
}
