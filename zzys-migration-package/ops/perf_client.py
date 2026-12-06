import json, os, time, concurrent.futures, urllib.request

B = 'http://localhost:8080/api'
TOKEN = ''


def _login():
    data = json.dumps({"username": "admin",
                       "password": os.environ.get("ADMIN_PASSWORD", "change-me")}).encode()
    r = urllib.request.Request(B + '/auth/login', data=data,
                               headers={'Content-Type': 'application/json'}, method='POST')
    with urllib.request.urlopen(r, timeout=10) as resp:
        return json.loads(resp.read())['data']['token']


def _call(path, data=None):
    headers = {'Authorization': 'Bearer ' + TOKEN}
    body = None
    method = 'GET'
    if data is not None:
        headers['Content-Type'] = 'application/json'
        body = json.dumps(data).encode()
        method = 'POST'
    r = urllib.request.Request(B + path, data=body, headers=headers, method=method)
    try:
        with urllib.request.urlopen(r, timeout=15) as resp:
            return resp.status
    except Exception as exc:
        return getattr(exc, 'code', 0)


def bench(name, path, data=None, n=200, workers=20):
    t = time.time()
    with concurrent.futures.ThreadPoolExecutor(max_workers=workers) as ex:
        codes = list(ex.map(lambda _: _call(path, data), range(n)))
    wall = time.time() - t
    ok = sum(1 for c in codes if c == 200)
    print(f"{name:42s} {ok}/{n} ok  wall={wall:.2f}s  ~{n/wall:.0f} req/s  (workers={workers})")


TOKEN = _login()
print('token_len', len(TOKEN))
bench('GET /health', '/health', None, 300, 30)
bench('GET /families', '/families?page=1&pageSize=10', None, 300, 30)
bench('POST /village/person-search/search', '/village/person-search/search',
      {"page": 1, "pageSize": 10}, 300, 30)
bench('GET /village/dashboard', '/village/dashboard', None, 200, 20)
